package com.ecommerce.inventory_service.controller;

import com.ecommerce.inventory_service.dto.AddInventory;
import com.ecommerce.inventory_service.entity.Inventory;
import com.ecommerce.inventory_service.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{id}")
    public String checkProduct(@PathVariable Long id){
        return inventoryService.checkStock(id);
    }

    @PostMapping
    public ResponseEntity<Inventory> addInventory(@RequestBody AddInventory addInventory){
//        try {
//            Thread.sleep(998);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        return ResponseEntity.ok(inventoryService.addInventory(addInventory));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateInventory(@PathVariable Long id){
        return inventoryService.updateInventory(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }
}
