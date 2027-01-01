package com.ecommerce.order_service.client.config;

import feign.Logger;
import feign.Request;
import feign.Retryer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {
    @Bean
    public Logger.Level feignLoggerLevel(){
        return Logger.Level.FULL;
    }

    @Bean
    public Request.Options timeOut(){
        return new Request.Options(6000 , 6000);
    }

    @Bean
    public Retryer retry(){
        return new Retryer.Default(100 , 1000 , 4);
    }
}
