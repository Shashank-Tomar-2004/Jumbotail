package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.domain.DeliverySpeed;

import java.math.BigDecimal;

public interface DeliverySpeedChargePolicy {
    boolean supports(DeliverySpeed deliverySpeed);

    BigDecimal additionalCharge(double totalWeightKg);
}
