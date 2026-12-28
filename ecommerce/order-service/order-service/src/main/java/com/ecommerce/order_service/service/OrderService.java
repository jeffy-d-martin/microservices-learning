package com.ecommerce.order_service.service;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {
    private final RestTemplate restTemplate;

    public OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String orderService(String id){
        String word = restTemplate.getForObject(
                "http://localhost:8000/inventory/" + id ,
                String.class
        );

        return "Avaliable".equals(word) ?
                "STOCK AVALIABLE" : "OUT OF STOCK";
    }
}
