package com.ecommerce.inventory_service.service;


import com.ecommerce.inventory_service.dto.AddInventory;
import com.ecommerce.inventory_service.entity.Inventory;
import com.ecommerce.inventory_service.repository.InventoryRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;


    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public String checkStock(Long id){
        Optional<Inventory> product = inventoryRepository.findById(id);
        if (product.isEmpty() || product.get().getStock() <= 0) {
            return "OUT OF STOCK";
        }
        return "STOCK AVAILABLE";
    }

    public Inventory addInventory(AddInventory addInventory){
        if (addInventory.getId() != null) {
            Optional<Inventory> existing = inventoryRepository.findById(addInventory.getId());
            if (existing.isPresent()) {
                Inventory inventory = existing.get();
                inventory.setStock(inventory.getStock() + addInventory.getStock());
                if (addInventory.getName() != null && !addInventory.getName().isBlank()) {
                    inventory.setName(addInventory.getName());
                }
                return inventoryRepository.save(inventory);
            }
        }
        Inventory inventory = new Inventory(addInventory.getName(), addInventory.getStock());
        return inventoryRepository.save(inventory);
    }

    public Optional<Inventory> updateInventory(Long id){
        Optional<Inventory> existing = inventoryRepository.findById(id);
        if (existing.isEmpty() || existing.get().getStock() <= 0) {
            return Optional.empty();
        }
        Inventory inventory = existing.get();
        inventory.setStock(inventory.getStock() - 1);
        return Optional.of(inventoryRepository.save(inventory));
    }
}
