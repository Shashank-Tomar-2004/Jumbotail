package com.jumbotail.shipping.api.dto;

import com.jumbotail.shipping.domain.TransportMode;

import java.math.BigDecimal;

public record ShippingChargeResponse(BigDecimal shippingCharge, TransportMode transportMode, double distanceKm) {
}
