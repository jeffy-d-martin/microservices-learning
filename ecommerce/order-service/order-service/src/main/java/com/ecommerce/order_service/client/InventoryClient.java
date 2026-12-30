package com.ecommerce.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "order-inventory",
        url = "http://localhost:8000/inventory"
)
public interface InventoryClient {

    @GetMapping("/{id}")
    String checkProduct(@PathVariable String id);
}
