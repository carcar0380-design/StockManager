package com.stockmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Indicamos que esta es nuestra aplicación Spring Boot.
@SpringBootApplication
public class AplicacionStockManager {

    public static void main(String[] args) {

        // Iniciamos la aplicación.
        SpringApplication.run(AplicacionStockManager.class, args);
    }
}

