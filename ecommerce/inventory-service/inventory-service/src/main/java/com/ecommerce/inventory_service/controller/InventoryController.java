package com.ecommerce.inventory_service.controller;

import com.ecommerce.inventory_service.dto.AddInventory;
import com.ecommerce.inventory_service.entity.Inventory;
import com.ecommerce.inventory_service.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{id}")
    public String checkProduct(@PathVariable String id){
        return inventoryService.checkStock(new Long(id));
    }

    @PostMapping
    public void addInventory(@RequestBody AddInventory addInventory){
        inventoryService.addInventory(addInventory);
    }


    @PutMapping("/{id}")
    public Inventory updateInventory(@PathVariable String id){
        return inventoryService.updateInventory(id);
    }
}
