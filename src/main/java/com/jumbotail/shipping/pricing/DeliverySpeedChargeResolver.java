package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.domain.DeliverySpeed;
import com.jumbotail.shipping.exception.ApiException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DeliverySpeedChargeResolver {

    private final List<DeliverySpeedChargePolicy> policies;

    public DeliverySpeedChargeResolver(List<DeliverySpeedChargePolicy> policies) {
        this.policies = policies;
    }

    public DeliverySpeedChargePolicy resolve(DeliverySpeed deliverySpeed) {
        return policies.stream()
                .filter(policy -> policy.supports(deliverySpeed))
                .findFirst()
                .orElseThrow(() -> new ApiException(
                        "DELIVERY_SPEED_NOT_SUPPORTED",
                        "Unsupported delivery speed: " + deliverySpeed,
                        HttpStatus.BAD_REQUEST));
    }
}
