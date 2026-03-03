package com.jumbotail.shipping.service;

import com.jumbotail.shipping.api.dto.CalculateShippingChargeRequest;
import com.jumbotail.shipping.api.dto.CalculateShippingChargeResponse;
import com.jumbotail.shipping.api.dto.NearestWarehouseResponse;
import com.jumbotail.shipping.api.dto.OrderItemRequest;
import com.jumbotail.shipping.api.dto.ShippingChargeResponse;
import com.jumbotail.shipping.domain.DeliverySpeed;
import com.jumbotail.shipping.entity.Customer;
import com.jumbotail.shipping.entity.Product;
import com.jumbotail.shipping.entity.Warehouse;
import com.jumbotail.shipping.exception.ApiException;
import com.jumbotail.shipping.pricing.DeliverySpeedChargePolicy;
import com.jumbotail.shipping.pricing.DeliverySpeedChargeResolver;
import com.jumbotail.shipping.pricing.TransportRatePolicy;
import com.jumbotail.shipping.pricing.TransportRateResolver;
import com.jumbotail.shipping.repository.CustomerRepository;
import com.jumbotail.shipping.repository.ProductRepository;
import com.jumbotail.shipping.repository.WarehouseRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class ShippingChargeService {

    private static final BigDecimal BASE_COURIER_CHARGE = BigDecimal.TEN;

    private final WarehouseRepository warehouseRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final WarehouseService warehouseService;
    private final DistanceCalculator distanceCalculator;
    private final TransportRateResolver transportRateResolver;
    private final DeliverySpeedChargeResolver deliverySpeedChargeResolver;

    public ShippingChargeService(
            WarehouseRepository warehouseRepository,
            CustomerRepository customerRepository,
            ProductRepository productRepository,
            WarehouseService warehouseService,
            DistanceCalculator distanceCalculator,
            TransportRateResolver transportRateResolver,
            DeliverySpeedChargeResolver deliverySpeedChargeResolver
    ) {
        this.warehouseRepository = warehouseRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.warehouseService = warehouseService;
        this.distanceCalculator = distanceCalculator;
        this.transportRateResolver = transportRateResolver;
        this.deliverySpeedChargeResolver = deliverySpeedChargeResolver;
    }

    @Cacheable(value = "shippingCharge", key = "#warehouseId + ':' + #customerId + ':' + #deliverySpeed + ':' + #weightKg")
    public ShippingChargeResponse calculateFromWarehouse(
            Long warehouseId,
            Long customerId,
            String deliverySpeed,
            Double weightKg
    ) {
        if (weightKg == null || weightKg <= 0) {
            throw new ApiException("INVALID_WEIGHT", "weightKg must be greater than 0", HttpStatus.BAD_REQUEST);
        }

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() -> new ApiException("WAREHOUSE_NOT_FOUND", "Warehouse not found: " + warehouseId, HttpStatus.NOT_FOUND));

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ApiException("CUSTOMER_NOT_FOUND", "Customer not found: " + customerId, HttpStatus.NOT_FOUND));

        if (!Boolean.TRUE.equals(customer.getServiceable())) {
            throw new ApiException("UNSUPPORTED_DELIVERY_LOCATION", "Customer location is not serviceable", HttpStatus.BAD_REQUEST);
        }

        DeliverySpeed speed = DeliverySpeed.fromString(deliverySpeed);
        double distanceKm = distanceCalculator.calculateInKm(
                warehouse.getLatitude(), warehouse.getLongitude(),
                customer.getLatitude(), customer.getLongitude());

        BigDecimal charge = calculateCharge(distanceKm, weightKg, speed);
        TransportRatePolicy transportPolicy = transportRateResolver.resolve(distanceKm);
        return new ShippingChargeResponse(charge, transportPolicy.transportMode(), round(distanceKm));
    }

    public CalculateShippingChargeResponse calculateForSellerAndCustomer(CalculateShippingChargeRequest request) {
        Long productForNearestWarehouse = resolveProductForNearestWarehouse(request);
        NearestWarehouseResponse nearestWarehouse = warehouseService.findNearestWarehouse(request.sellerId(), productForNearestWarehouse);
        double totalWeight = calculateTotalWeight(request.sellerId(), request.items());
        ShippingChargeResponse shipping = calculateFromWarehouse(
                nearestWarehouse.warehouseId(),
                request.customerId(),
                request.deliverySpeed(),
                totalWeight
        );
        return new CalculateShippingChargeResponse(shipping.shippingCharge(), nearestWarehouse);
    }

    private Long resolveProductForNearestWarehouse(CalculateShippingChargeRequest request) {
        if (request.items() != null && !request.items().isEmpty()) {
            return request.items().getFirst().productId();
        }
        return productRepository.findAll().stream()
                .filter(product -> product.getSeller().getId().equals(request.sellerId()))
                .findFirst()
                .map(Product::getId)
                .orElseThrow(() -> new ApiException(
                        "NO_PRODUCTS_FOR_SELLER",
                        "No products found for seller: " + request.sellerId(),
                        HttpStatus.BAD_REQUEST));
    }

    private double calculateTotalWeight(Long sellerId, List<OrderItemRequest> items) {
        if (items == null || items.isEmpty()) {
            return 1.0;
        }

        return items.stream()
                .mapToDouble(item -> {
                    Product product = productRepository.findById(item.productId())
                            .orElseThrow(() -> new ApiException(
                                    "PRODUCT_NOT_FOUND",
                                    "Product not found: " + item.productId(),
                                    HttpStatus.NOT_FOUND));
                    if (!product.getSeller().getId().equals(sellerId)) {
                        throw new ApiException(
                                "PRODUCT_SELLER_MISMATCH",
                                "Product " + product.getId() + " does not belong to seller " + sellerId,
                                HttpStatus.BAD_REQUEST);
                    }
                    return product.getWeightKg() * item.quantity();
                })
                .sum();
    }

    private BigDecimal calculateCharge(double distanceKm, double totalWeightKg, DeliverySpeed speed) {
        TransportRatePolicy transportPolicy = transportRateResolver.resolve(distanceKm);
        DeliverySpeedChargePolicy speedChargePolicy = deliverySpeedChargeResolver.resolve(speed);

        BigDecimal transportCharge = BigDecimal.valueOf(distanceKm)
                .multiply(transportPolicy.ratePerKmPerKg())
                .multiply(BigDecimal.valueOf(totalWeightKg));

        BigDecimal total = transportCharge
                .add(BASE_COURIER_CHARGE)
                .add(speedChargePolicy.additionalCharge(totalWeightKg));

        return total.setScale(2, RoundingMode.HALF_UP);
    }

    private double round(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
