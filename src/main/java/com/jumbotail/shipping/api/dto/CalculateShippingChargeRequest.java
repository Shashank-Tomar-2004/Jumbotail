package com.jumbotail.shipping.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CalculateShippingChargeRequest(
        @NotNull(message = "sellerId is required")
        Long sellerId,
        @NotNull(message = "customerId is required")
        Long customerId,
        @NotBlank(message = "deliverySpeed is required")
        String deliverySpeed,
        List<@Valid OrderItemRequest> items
) {
}
