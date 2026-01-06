package com.practicaltest.getpost.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.practicaltest.getpost.models.dto.requests.CreateProductRequest;
// import com.practicaltest.getpost.models.dto.responses.ProductResponse;


@Service
public class ProductService {
    
    private static final String BASE_URL = "https://api.escuelajs.co/api/v1/products";

    private final RestTemplate restTemplate;

    public ProductService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }

    // public ProductResponse createProduct(CreateProductRequest request){

    //     return restTemplate.postForObject(BASE_URL, request, ProductResponse.class);
    // }

    public String createProduct(CreateProductRequest request){

        String productResponse = restTemplate.postForObject(BASE_URL, request, String.class);

        System.out.println("Response Body: \n" + productResponse);

        return productResponse;
    }
}
