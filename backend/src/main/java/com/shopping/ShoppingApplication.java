package com.shopping;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShoppingApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(ShoppingApplication.class, args);
        System.out.println("Shopping Application Started on http://localhost:8080");
    }
}
