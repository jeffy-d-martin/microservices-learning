package com.ecommerce.inventory_service.controller;


import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @PostMapping("/{id}")
    public String inventoryProduct(@PathVariable String id){
        return id.equals("1") ? "STOCK" : "NOT AVALIBLE";
    }
}
