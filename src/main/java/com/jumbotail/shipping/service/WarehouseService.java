package com.jumbotail.shipping.service;

import com.jumbotail.shipping.api.dto.NearestWarehouseResponse;
import com.jumbotail.shipping.api.dto.WarehouseLocationDto;
import com.jumbotail.shipping.entity.Product;
import com.jumbotail.shipping.entity.Seller;
import com.jumbotail.shipping.entity.Warehouse;
import com.jumbotail.shipping.exception.ApiException;
import com.jumbotail.shipping.repository.ProductRepository;
import com.jumbotail.shipping.repository.SellerRepository;
import com.jumbotail.shipping.repository.WarehouseRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final SellerRepository sellerRepository;
    private final ProductRepository productRepository;
    private final DistanceCalculator distanceCalculator;

    public WarehouseService(
            WarehouseRepository warehouseRepository,
            SellerRepository sellerRepository,
            ProductRepository productRepository,
            DistanceCalculator distanceCalculator
    ) {
        this.warehouseRepository = warehouseRepository;
        this.sellerRepository = sellerRepository;
        this.productRepository = productRepository;
        this.distanceCalculator = distanceCalculator;
    }

    @Cacheable(value = "nearestWarehouse", key = "#sellerId + ':' + #productId")
    public NearestWarehouseResponse findNearestWarehouse(Long sellerId, Long productId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ApiException("SELLER_NOT_FOUND", "Seller not found: " + sellerId, HttpStatus.NOT_FOUND));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ApiException("PRODUCT_NOT_FOUND", "Product not found: " + productId, HttpStatus.NOT_FOUND));

        if (!product.getSeller().getId().equals(sellerId)) {
            throw new ApiException("PRODUCT_SELLER_MISMATCH", "Product does not belong to seller", HttpStatus.BAD_REQUEST);
        }

        Warehouse nearest = warehouseRepository.findByActiveTrue().stream()
                .min((w1, w2) -> Double.compare(
                        distanceCalculator.calculateInKm(seller.getLatitude(), seller.getLongitude(), w1.getLatitude(), w1.getLongitude()),
                        distanceCalculator.calculateInKm(seller.getLatitude(), seller.getLongitude(), w2.getLatitude(), w2.getLongitude())))
                .orElseThrow(() -> new ApiException("WAREHOUSE_NOT_FOUND", "No active warehouses found", HttpStatus.NOT_FOUND));

        return new NearestWarehouseResponse(
                nearest.getId(),
                new WarehouseLocationDto(nearest.getLatitude(), nearest.getLongitude()));
    }
}
