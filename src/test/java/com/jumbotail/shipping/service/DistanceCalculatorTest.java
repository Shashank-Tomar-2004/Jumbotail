package com.jumbotail.shipping.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DistanceCalculatorTest {

    private final DistanceCalculator distanceCalculator = new DistanceCalculator();

    @Test
    void shouldReturnZeroForSameCoordinates() {
        double distance = distanceCalculator.calculateInKm(12.0, 77.0, 12.0, 77.0);
        assertEquals(0.0, distance, 0.0001);
    }

    @Test
    void shouldCalculateNonZeroDistance() {
        double distance = distanceCalculator.calculateInKm(12.9716, 77.5946, 19.0760, 72.8777);
        assertTrue(distance > 800.0);
        assertTrue(distance < 900.0);
    }
}
