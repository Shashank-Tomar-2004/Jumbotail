package com.jumbotail.shipping.domain;

public enum DeliverySpeed {
    STANDARD,
    EXPRESS;

    public static DeliverySpeed fromString(String value) {
        if (value == null) {
            return STANDARD;
        }
        return switch (value.trim().toUpperCase()) {
            case "STANDARD" -> STANDARD;
            case "EXPRESS" -> EXPRESS;
            default -> throw new IllegalArgumentException("Unsupported delivery speed: " + value);
        };
    }
}
