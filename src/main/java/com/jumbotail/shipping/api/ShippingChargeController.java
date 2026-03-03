package com.jumbotail.shipping.api;

import com.jumbotail.shipping.api.dto.CalculateShippingChargeRequest;
import com.jumbotail.shipping.api.dto.CalculateShippingChargeResponse;
import com.jumbotail.shipping.api.dto.ShippingChargeResponse;
import com.jumbotail.shipping.service.ShippingChargeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/shipping-charge")
public class ShippingChargeController {

    private final ShippingChargeService shippingChargeService;

    public ShippingChargeController(ShippingChargeService shippingChargeService) {
        this.shippingChargeService = shippingChargeService;
    }

    @GetMapping
    public ShippingChargeResponse getShippingCharge(
            @RequestParam Long warehouseId,
            @RequestParam Long customerId,
            @RequestParam(defaultValue = "standard") String deliverySpeed,
            @RequestParam(defaultValue = "1.0") Double weightKg
    ) {
        return shippingChargeService.calculateFromWarehouse(warehouseId, customerId, deliverySpeed, weightKg);
    }

    @PostMapping("/calculate")
    public CalculateShippingChargeResponse calculateShippingCharge(@Valid @RequestBody CalculateShippingChargeRequest request) {
        return shippingChargeService.calculateForSellerAndCustomer(request);
    }
}
