package com.eventmanagement.controller;

import com.eventmanagement.model.Registration;
import com.eventmanagement.model.User;
import com.eventmanagement.model.Event;
import com.eventmanagement.service.RegistrationService;
import com.eventmanagement.service.UserService;
import com.eventmanagement.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * REST Controller for Registration operations
 * Handles API endpoints for user event registration
 */
@RestController
@RequestMapping("/registrations")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RegistrationController {

    private final RegistrationService registrationService;
    private final UserService userService;
    private final EventService eventService;

    /**
     * Register a user for an event
     * POST /api/registrations
     */
    @PostMapping
    public ResponseEntity<?> registerUserForEvent(@RequestBody Map<String, Long> payload) {
        try {
            Long userId = payload.get("userId");
            Long eventId = payload.get("eventId");

            Optional<User> user = userService.getUserById(userId);
            Optional<Event> event = eventService.getEventById(eventId);

            if (user.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "User not found"));
            }
            if (event.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Event not found"));
            }

            Registration registration = registrationService.registerUserForEvent(user.get(), event.get());
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("message", "Registered successfully", "registration", registration));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get registration by ID
     * GET /api/registrations/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getRegistrationById(@PathVariable Long id) {
        Optional<Registration> registration = registrationService.getRegistrationById(id);
        if (registration.isPresent()) {
            return ResponseEntity.ok(registration.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Registration not found"));
        }
    }

    /**
     * Get all registrations for a user
     * GET /api/registrations/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserRegistrations(@PathVariable Long userId) {
        Optional<User> user = userService.getUserById(userId);
        if (user.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "User not found"));
        }
        List<Registration> registrations = registrationService.getUserRegistrations(user.get());
        return ResponseEntity.ok(registrations);
    }

    /**
     * Get all registrations for an event
     * GET /api/registrations/event/{eventId}
     */
    @GetMapping("/event/{eventId}")
    public ResponseEntity<?> getEventRegistrations(@PathVariable Long eventId) {
        Optional<Event> event = eventService.getEventById(eventId);
        if (event.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Event not found"));
        }
        List<Registration> registrations = registrationService.getEventRegistrations(event.get());
        return ResponseEntity.ok(registrations);
    }

    /**
     * Get confirmed registrations for an event
     * GET /api/registrations/event/{eventId}/confirmed
     */
    @GetMapping("/event/{eventId}/confirmed")
    public ResponseEntity<?> getConfirmedRegistrations(@PathVariable Long eventId) {
        Optional<Event> event = eventService.getEventById(eventId);
        if (event.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Event not found"));
        }
        List<Registration> registrations = registrationService.getConfirmedRegistrations(event.get());
        return ResponseEntity.ok(registrations);
    }

    /**
     * Check if user is registered for event
     * GET /api/registrations/check?userId={userId}&eventId={eventId}
     */
    @GetMapping("/check")
    public ResponseEntity<Map<String, Object>> checkRegistration(
            @RequestParam Long userId,
            @RequestParam Long eventId) {
        boolean isRegistered = registrationService.isUserRegisteredForEvent(userId, eventId);
        return ResponseEntity.ok(Map.of("isRegistered", isRegistered));
    }

    /**
     * Cancel registration
     * DELETE /api/registrations/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelRegistration(@PathVariable Long id) {
        try {
            registrationService.cancelRegistration(id);
            return ResponseEntity.ok(Map.of("message", "Registration cancelled successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Update registration status (Admin only)
     * PATCH /api/registrations/{id}/status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateRegistrationStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> payload) {
        try {
            String status = payload.get("status");
            registrationService.updateRegistrationStatus(id, status);
            return ResponseEntity.ok(Map.of("message", "Registration status updated successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get all registrations
     * GET /api/registrations
     */
    @GetMapping
    public ResponseEntity<List<Registration>> getAllRegistrations() {
        List<Registration> registrations = registrationService.getAllRegistrations();
        return ResponseEntity.ok(registrations);
    }

    /**
     * Get registered users count for an event
     * GET /api/registrations/event/{eventId}/count
     */
    @GetMapping("/event/{eventId}/count")
    public ResponseEntity<?> getRegistrationCount(@PathVariable Long eventId) {
        try {
            long count = registrationService.getConfirmedRegistrationCount(eventId);
            return ResponseEntity.ok(Map.of("eventId", eventId, "registrationCount", count));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
