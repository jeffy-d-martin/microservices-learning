package com.ecommerce.order_service.client.config;

import com.ecommerce.order_service.exception.FeignClientException;
import feign.*;
import feign.codec.Encoder;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Configuration
public class FeignConfig {
    @Bean
    public Logger.Level feignLoggerLevel(){
        return Logger.Level.FULL;
    }

    @Bean
    public Request.Options timeOut(){
        return new Request.Options( 100 , 1000);
    }

    @Bean
    public Retryer retry(){
        return new Retryer.Default(100 , 1000 , 4);
    }

    @Bean
    public RequestInterceptor requestInterceptor(){
        return requestTemplate -> {
            requestTemplate.header("x-correlation-id" , UUID.randomUUID().toString());
        };
    }

    @Bean
    public ErrorDecoder exception(){
        return new FeignClientException();
    }
}
