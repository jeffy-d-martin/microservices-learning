package com.ecommerce.inventory_service.dto;

public class AddInventory {
    private Long id;
    private String name;

    public AddInventory(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public AddInventory() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
