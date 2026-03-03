package com.jumbotail.shipping.api.dto;

import java.math.BigDecimal;

public record CalculateShippingChargeResponse(
        BigDecimal shippingCharge,
        NearestWarehouseResponse nearestWarehouse
) {
}
