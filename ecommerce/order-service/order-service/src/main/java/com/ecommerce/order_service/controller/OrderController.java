package com.ecommerce.order_service.controller;

import com.ecommerce.order_service.dto.AddInventoryRequest;
import com.ecommerce.order_service.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public String checkProduct(@PathVariable String id){
        return orderService.checkProduct(id);
    }

    @PostMapping("/{id}")
    public String orderProduct(@PathVariable String id){
        return orderService.orderProduct(id);
    }

    @PostMapping("/stock")
    public String addStock(@RequestBody AddInventoryRequest request){
        return orderService.addStock(request);
    }
}
