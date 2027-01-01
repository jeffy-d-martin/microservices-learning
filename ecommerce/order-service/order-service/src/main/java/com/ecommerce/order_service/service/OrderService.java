package com.ecommerce.order_service.service;

import com.ecommerce.order_service.client.InventoryClient;
import com.ecommerce.order_service.dto.AddInventoryRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OrderService {
    private static final String INVENTORY_BASE_URL = "http://localhost:8000/inventory";
    private final RestClient restClient;
    private final InventoryClient inventoryClient;

    public OrderService(RestClient restClient, InventoryClient inventoryClient) {
        this.restClient = restClient;
        this.inventoryClient = inventoryClient;
    }

    public String checkProduct(String id) {
//        String status = restClient.get()
//                .uri(INVENTORY_BASE_URL + "/{id}", id)
//                .retrieve()
//                .body(String.class);
        String status = inventoryClient.checkProduct(id);

        return "STOCK AVAILABLE".equals(status) ? "STOCK AVAILABLE" : "OUT OF STOCK";
    }

    public String orderProduct(String id) {
        String status = checkProduct(id);
        if ("STOCK AVAILABLE".equals(status)) {
//            restClient.put()
//                    .uri(INVENTORY_BASE_URL + "/{id}", id)
//                    .retrieve()
//                    .toBodilessEntity();
            inventoryClient.orderProduct(new Long(id));
            return "Order placed successfully for product " + id;
        }
        return "OUT OF STOCK";
    }

    public String addStock(AddInventoryRequest request) {
//        restClient.post()
//                .uri(INVENTORY_BASE_URL)
//                .body(request)
//                .retrieve()
//                .toBodilessEntity();



        inventoryClient.addInventory(request);
        return "Stock added successfully";
    }
}
