package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.domain.TransportMode;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AeroplaneRatePolicy implements TransportRatePolicy {

    @Override
    public boolean supports(double distanceKm) {
        return distanceKm > 500.0;
    }

    @Override
    public BigDecimal ratePerKmPerKg() {
        return BigDecimal.valueOf(1.0);
    }

    @Override
    public TransportMode transportMode() {
        return TransportMode.AEROPLANE;
    }
}
