package com.eventmanagement.service;

import com.eventmanagement.model.Registration;
import com.eventmanagement.model.User;
import com.eventmanagement.model.Event;
import com.eventmanagement.repository.RegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for Registration entity
 * Handles all business logic related to event registrations
 */
@Service
@RequiredArgsConstructor
@Transactional
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventService eventService;

    /**
     * Register a user for an event
     * @param user the user
     * @param event the event
     * @return the registration
     * @throws RuntimeException if user is already registered or event is full
     */
    public Registration registerUserForEvent(User user, Event event) {
        // Check if user is already registered
        if (registrationRepository.existsByUserUserIdAndEventEventId(user.getUserId(), event.getEventId())) {
            throw new RuntimeException("User is already registered for this event");
        }

        // Check if event has available capacity
        if (!eventService.hasAvailableCapacity(event.getEventId())) {
            throw new RuntimeException("Event is full - no available capacity");
        }

        Registration registration = new Registration(user, event);
        registrationRepository.save(registration);

        // Increment event registered count
        eventService.incrementRegisteredCount(event.getEventId());

        return registration;
    }

    /**
     * Get registration by ID
     * @param registrationId the registration id
     * @return Optional containing the registration
     */
    public Optional<Registration> getRegistrationById(Long registrationId) {
        return registrationRepository.findById(registrationId);
    }

    /**
     * Get all registrations for a user
     * @param user the user
     * @return list of registrations
     */
    public List<Registration> getUserRegistrations(User user) {
        return registrationRepository.findByUser(user);
    }

    /**
     * Get all registrations for an event
     * @param event the event
     * @return list of registrations
     */
    public List<Registration> getEventRegistrations(Event event) {
        return registrationRepository.findByEvent(event);
    }

    /**
     * Get confirmed registrations for an event
     * @param event the event
     * @return list of confirmed registrations
     */
    public List<Registration> getConfirmedRegistrations(Event event) {
        return registrationRepository.findByEventAndStatus(event, "CONFIRMED");
    }

    /**
     * Check if user is registered for event
     * @param userId the user id
     * @param eventId the event id
     * @return true if registered
     */
    public boolean isUserRegisteredForEvent(Long userId, Long eventId) {
        return registrationRepository.existsByUserUserIdAndEventEventId(userId, eventId);
    }

    /**
     * Cancel a registration
     * @param registrationId the registration id
     */
    public void cancelRegistration(Long registrationId) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RuntimeException("Registration not found with id: " + registrationId));

        registrationRepository.delete(registration);

        // Decrement event registered count
        eventService.decrementRegisteredCount(registration.getEvent().getEventId());
    }

    /**
     * Update registration status
     * @param registrationId the registration id
     * @param status the new status
     */
    public void updateRegistrationStatus(Long registrationId, String status) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RuntimeException("Registration not found with id: " + registrationId));
        registration.setStatus(status);
        registrationRepository.save(registration);
    }

    /**
     * Get all registrations
     * @return list of all registrations
     */
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    /**
     * Count confirmed registrations for an event
     * @param eventId the event id
     * @return count of confirmed registrations
     */
    public long getConfirmedRegistrationCount(Long eventId) {
        return registrationRepository.countByEventEventIdAndStatus(eventId, "CONFIRMED");
    }

    /**
     * Get registered users for an event
     * @param event the event
     * @return list of users registered for the event
     */
    public List<User> getRegisteredUsers(Event event) {
        List<Registration> registrations = getEventRegistrations(event);
        return registrations.stream()
                .filter(r -> "CONFIRMED".equals(r.getStatus()))
                .map(Registration::getUser)
                .toList();
    }

    /**
     * Mark attendance for a user
     * @param registrationId the registration id
     */
    public void markAttendance(Long registrationId) {
        updateRegistrationStatus(registrationId, "ATTENDED");
    }
}
