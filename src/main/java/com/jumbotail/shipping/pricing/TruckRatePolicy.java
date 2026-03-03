package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.domain.TransportMode;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TruckRatePolicy implements TransportRatePolicy {

    @Override
    public boolean supports(double distanceKm) {
        return distanceKm > 100.0 && distanceKm <= 500.0;
    }

    @Override
    public BigDecimal ratePerKmPerKg() {
        return BigDecimal.valueOf(2.0);
    }

    @Override
    public TransportMode transportMode() {
        return TransportMode.TRUCK;
    }
}
