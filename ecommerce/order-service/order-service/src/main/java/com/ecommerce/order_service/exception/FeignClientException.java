package com.ecommerce.order_service.exception;

import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignClientException implements ErrorDecoder {

    @Override
    public Exception decode(String s , Response response){
        if(response.status() == 404){
            return new RuntimeException("Not Found");
        }
        return new RuntimeException("the error : " + response.status());
    }

}
