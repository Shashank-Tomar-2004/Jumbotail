package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.domain.DeliverySpeed;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class StandardDeliveryChargePolicy implements DeliverySpeedChargePolicy {
    @Override
    public boolean supports(DeliverySpeed deliverySpeed) {
        return deliverySpeed == DeliverySpeed.STANDARD;
    }

    @Override
    public BigDecimal additionalCharge(double totalWeightKg) {
        return BigDecimal.ZERO;
    }
}
