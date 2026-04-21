package com.eventmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for Event Management System
 * This class starts the Spring Boot application
 */
@SpringBootApplication
public class EventManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventManagementApplication.class, args);
        System.out.println("=====================================");
        System.out.println("Event Management System Started");
        System.out.println("Server running on http://localhost:8080");
        System.out.println("=====================================");
    }
}
