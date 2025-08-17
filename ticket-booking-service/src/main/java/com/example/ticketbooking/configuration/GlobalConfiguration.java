package com.example.ticketbooking.configuration;


import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class GlobalConfiguration {


    @Bean
    @LoadBalanced //this tell to resolve service name via Eureka
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
}
