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
        if(product.isEmpty()) return "OUT OF STOCK";
        else return "STOCK AVAIBLE";
    }

    public void addInventory(AddInventory addInventory){
        Inventory inventory = new Inventory(addInventory.getName() , addInventory.getStock());
        inventoryRepository.save(inventory);
    }

    public Inventory updateInventory(String id){
        Inventory inventory = inventoryRepository.getById(new Long(id));
        inventory.setStock(inventory.getStock() - 1);
        return inventoryRepository.save(inventory);
    }
}
