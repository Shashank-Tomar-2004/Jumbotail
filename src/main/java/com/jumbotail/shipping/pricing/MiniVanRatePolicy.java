package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.domain.TransportMode;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MiniVanRatePolicy implements TransportRatePolicy {

    @Override
    public boolean supports(double distanceKm) {
        return distanceKm <= 100.0;
    }

    @Override
    public BigDecimal ratePerKmPerKg() {
        return BigDecimal.valueOf(3.0);
    }

    @Override
    public TransportMode transportMode() {
        return TransportMode.MINI_VAN;
    }
}
