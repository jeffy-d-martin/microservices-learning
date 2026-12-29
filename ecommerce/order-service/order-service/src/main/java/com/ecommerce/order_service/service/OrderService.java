package com.ecommerce.order_service.service;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {
    private final RestTemplate restTemplate;
    private final RestClient restClient;

    public OrderService(RestTemplate restTemplate, RestClient restClient) {
        this.restTemplate = restTemplate;
        this.restClient = restClient;
    }

    public String checkProduct(String id){
//        String word = restTemplate.getForObject(
//                "http://localhost:8000/inventory/" + id ,
//                String.class
//        );

        String word = restClient.get()
                .uri("http://localhost:8000/inventory/" + id )
                .retrieve()
                .body(String.class);

        return "STOCK AVAIBLE".equals(word) ?
                "STOCK AVALIABLE" : "OUT OF STOCK";
    }
}
