package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.domain.DeliverySpeed;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ExpressDeliveryChargePolicy implements DeliverySpeedChargePolicy {
    @Override
    public boolean supports(DeliverySpeed deliverySpeed) {
        return deliverySpeed == DeliverySpeed.EXPRESS;
    }

    @Override
    public BigDecimal additionalCharge(double totalWeightKg) {
        return BigDecimal.valueOf(totalWeightKg).multiply(BigDecimal.valueOf(1.2));
    }
}
