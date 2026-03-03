package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.domain.TransportMode;

import java.math.BigDecimal;

public interface TransportRatePolicy {
    boolean supports(double distanceKm);

    BigDecimal ratePerKmPerKg();

    TransportMode transportMode();
}
