package com.eventmanagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Health and Welcome Controller
 * Provides basic health check and API information endpoints
 */
@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
public class HealthController {

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Event Management System is running");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        return ResponseEntity.ok(response);
    }

    /**
     * Welcome endpoint
     */
    @GetMapping("")
    public ResponseEntity<Map<String, Object>> welcome() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Welcome to Event Management System API");
        response.put("version", "1.0.0");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("events", "/api/events");
        endpoints.put("users", "/api/users");
        endpoints.put("registrations", "/api/registrations");
        endpoints.put("media", "/api/media");
        endpoints.put("health", "/api/health");
        
        response.put("availableEndpoints", endpoints);
        return ResponseEntity.ok(response);
    }
}
