package com.eventmanagement.repository;

import com.eventmanagement.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Event entity
 * Provides database access methods for Event
 */
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    /**
     * Find an event by title
     * @param title the event title
     * @return Optional containing the event if found
     */
    Optional<Event> findByTitle(String title);

    /**
     * Find all events by status
     * @param status the event status
     * @return list of events with the specified status
     */
    List<Event> findByStatus(String status);

    /**
     * Find all upcoming events
     * @return list of upcoming events
     */
    @Query("SELECT e FROM Event e WHERE e.eventDate > CURRENT_TIMESTAMP ORDER BY e.eventDate ASC")
    List<Event> findUpcomingEvents();

    /**
     * Find all past events
     * @return list of past events
     */
    @Query("SELECT e FROM Event e WHERE e.eventDate < CURRENT_TIMESTAMP ORDER BY e.eventDate DESC")
    List<Event> findPastEvents();

    /**
     * Find events by location
     * @param location the event location
     * @return list of events at the specified location
     */
    List<Event> findByLocation(String location);

    /**
     * Find events by category
     * @param category the event category
     * @return list of events in the specified category
     */
    List<Event> findByCategory(String category);

    /**
     * Find events within a date range
     * @param startDate the start date
     * @param endDate the end date
     * @return list of events between the dates
     */
    List<Event> findByEventDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Check if event has available capacity
     * @param eventId the event id
     * @return true if capacity is available
     */
    @Query("SELECT e.capacity > e.registeredCount FROM Event e WHERE e.eventId = ?1")
    boolean hasAvailableCapacity(Long eventId);
}
