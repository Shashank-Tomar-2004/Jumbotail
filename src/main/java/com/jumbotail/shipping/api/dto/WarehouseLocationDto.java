package com.jumbotail.shipping.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WarehouseLocationDto(double lat, @JsonProperty("long") double lng) {
}
