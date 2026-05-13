package com.rentacar.operaciones_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class OperacionesServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OperacionesServiceApplication.class, args);
    }
}