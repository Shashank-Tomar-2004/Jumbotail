package com.jumbotail.shipping.api;

import com.jumbotail.shipping.api.dto.NearestWarehouseResponse;
import com.jumbotail.shipping.service.WarehouseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/warehouse")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping("/nearest")
    public NearestWarehouseResponse getNearestWarehouse(
            @RequestParam Long sellerId,
            @RequestParam Long productId
    ) {
        return warehouseService.findNearestWarehouse(sellerId, productId);
    }
}
