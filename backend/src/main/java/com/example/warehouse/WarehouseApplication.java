package com.example.warehouse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application entry point for the Warehouse Management backend microservice.
 *
 * Spring Boot scans this package and its child packages for controllers,
 * services, repositories, entities, and configuration classes.
 */
@SpringBootApplication
public class WarehouseApplication {

    /**
     * Starts the embedded web server and initializes the Spring application context.
     *
     * @param args optional command-line arguments passed by Java or Docker
     */
    public static void main(String[] args) {
        SpringApplication.run(WarehouseApplication.class, args);
    }
}
