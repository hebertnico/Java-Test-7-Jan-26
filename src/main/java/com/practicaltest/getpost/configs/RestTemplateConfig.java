package com.practicaltest.getpost.configs;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate(){
        RestTemplate restTemplate = new RestTemplate();

        List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>();

        interceptors.add((request, body, execution) -> {

            request.getHeaders().add("Content-Type", "application/json");

            var response = execution.execute(request, body);

            System.out.println("\nResponse Code: " + response.getStatusCode());
            
            return response;
        });

        restTemplate.setInterceptors(interceptors);
        return restTemplate;
    }
    
}
