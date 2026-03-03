package com.jumbotail.shipping.pricing;

import com.jumbotail.shipping.exception.ApiException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransportRateResolver {

    private final List<TransportRatePolicy> policies;

    public TransportRateResolver(List<TransportRatePolicy> policies) {
        this.policies = policies;
    }

    public TransportRatePolicy resolve(double distanceKm) {
        return policies.stream()
                .filter(policy -> policy.supports(distanceKm))
                .findFirst()
                .orElseThrow(() -> new ApiException(
                        "TRANSPORT_MODE_NOT_FOUND",
                        "No transport mode configured for distance: " + distanceKm,
                        HttpStatus.INTERNAL_SERVER_ERROR));
    }
}
