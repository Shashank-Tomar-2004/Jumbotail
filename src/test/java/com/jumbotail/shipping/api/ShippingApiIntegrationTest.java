package com.jumbotail.shipping.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ShippingApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnNearestWarehouse() throws Exception {
        mockMvc.perform(get("/api/v1/warehouse/nearest")
                        .param("sellerId", "1")
                        .param("productId", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.warehouseId").isNumber())
                .andExpect(jsonPath("$.warehouseLocation.lat").isNumber())
                .andExpect(jsonPath("$.warehouseLocation.lng").isNumber());
    }

    @Test
    void shouldReturnShippingChargeForWarehouseAndCustomer() throws Exception {
        mockMvc.perform(get("/api/v1/shipping-charge")
                        .param("warehouseId", "1")
                        .param("customerId", "1")
                        .param("deliverySpeed", "standard")
                        .param("weightKg", "2.5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shippingCharge").isNumber())
                .andExpect(jsonPath("$.transportMode").isString())
                .andExpect(jsonPath("$.distanceKm").isNumber());
    }

    @Test
    void shouldReturnCalculatedShippingChargeForSellerCustomer() throws Exception {
        String payload = """
                {
                  "sellerId": 2,
                  "customerId": 2,
                  "deliverySpeed": "express",
                  "items": [
                    { "productId": 2, "quantity": 1 },
                    { "productId": 3, "quantity": 1 }
                  ]
                }
                """;

        mockMvc.perform(post("/api/v1/shipping-charge/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shippingCharge").isNumber())
                .andExpect(jsonPath("$.nearestWarehouse.warehouseId").isNumber());
    }

    @Test
    void shouldFailForUnserviceableCustomer() throws Exception {
        mockMvc.perform(get("/api/v1/shipping-charge")
                        .param("warehouseId", "1")
                        .param("customerId", "3")
                        .param("deliverySpeed", "standard")
                        .param("weightKg", "2"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("UNSUPPORTED_DELIVERY_LOCATION"));
    }
}
