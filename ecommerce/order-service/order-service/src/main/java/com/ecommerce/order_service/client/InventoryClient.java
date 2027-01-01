package com.ecommerce.order_service.client;

import com.ecommerce.order_service.client.config.FeignConfig;
import com.ecommerce.order_service.dto.AddInventoryRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "order-inventory",
        url = "http://localhost:8000/inventory",
        configuration = FeignConfig.class

)
public interface InventoryClient {

    @GetMapping("/{id}")
    String checkProduct(@PathVariable String id);

    @PutMapping("/{id}")
    void orderProduct(@PathVariable Long id);

    @PostMapping
    void addInventory(@RequestBody AddInventoryRequest request);



}
