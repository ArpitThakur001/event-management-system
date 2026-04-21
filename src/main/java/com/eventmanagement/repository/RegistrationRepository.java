package com.eventmanagement.repository;

import com.eventmanagement.model.Registration;
import com.eventmanagement.model.User;
import com.eventmanagement.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Registration entity
 * Provides database access methods for Registration
 */
@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    /**
     * Find all registrations for a specific user
     * @param user the user
     * @return list of registrations for the user
     */
    List<Registration> findByUser(User user);

    /**
     * Find all registrations for a specific event
     * @param event the event
     * @return list of registrations for the event
     */
    List<Registration> findByEvent(Event event);

    /**
     * Find a specific registration by user and event
     * @param user the user
     * @param event the event
     * @return Optional containing the registration if found
     */
    Optional<Registration> findByUserAndEvent(User user, Event event);

    /**
     * Check if a user is registered for an event
     * @param userId the user id
     * @param eventId the event id
     * @return true if user is registered for the event
     */
    boolean existsByUserUserIdAndEventEventId(Long userId, Long eventId);

    /**
     * Find all confirmed registrations for an event
     * @param event the event
     * @param status the registration status
     * @return list of registrations with the specified status
     */
    List<Registration> findByEventAndStatus(Event event, String status);

    /**
     * Count registrations for an event by status
     * @param eventId the event id
     * @param status the registration status
     * @return count of registrations
     */
    long countByEventEventIdAndStatus(Long eventId, String status);

    /**
     * Find all registrations by user id and status
     * @param userId the user id
     * @param status the registration status
     * @return list of registrations
     */
    List<Registration> findByUserUserIdAndStatus(Long userId, String status);
}
