package com.ventaperritos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la API REST — Venta de Perritos
 * Stack: Spring Boot 3.2 + Spring Data JPA + SQLite
 */
@SpringBootApplication
public class PerritosApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(PerritosApiApplication.class, args);
    }
}
