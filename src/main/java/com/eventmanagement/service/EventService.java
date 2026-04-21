package com.eventmanagement.service;

import com.eventmanagement.model.Event;
import com.eventmanagement.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for Event entity
 * Handles all business logic related to events
 */
@Service
@RequiredArgsConstructor
@Transactional
public class EventService {

    private final EventRepository eventRepository;

    /**
     * Create a new event
     * @param event the event to create
     * @return the created event
     */
    public Event createEvent(Event event) {
        event.setRegisteredCount(0);
        event.setStatus("UPCOMING");
        event.setCreatedAt(LocalDateTime.now());
        event.setUpdatedAt(LocalDateTime.now());
        return eventRepository.save(event);
    }

    /**
     * Get event by ID
     * @param eventId the event id
     * @return Optional containing the event
     */
    public Optional<Event> getEventById(Long eventId) {
        return eventRepository.findById(eventId);
    }

    /**
     * Get all events
     * @return list of all events
     */
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    /**
     * Get all upcoming events
     * @return list of upcoming events
     */
    public List<Event> getUpcomingEvents() {
        return eventRepository.findUpcomingEvents();
    }

    /**
     * Get all past events
     * @return list of past events
     */
    public List<Event> getPastEvents() {
        return eventRepository.findPastEvents();
    }

    /**
     * Get events by status
     * @param status the event status
     * @return list of events with the status
     */
    public List<Event> getEventsByStatus(String status) {
        return eventRepository.findByStatus(status);
    }

    /**
     * Get events by location
     * @param location the location
     * @return list of events at the location
     */
    public List<Event> getEventsByLocation(String location) {
        return eventRepository.findByLocation(location);
    }

    /**
     * Get events by category
     * @param category the category
     * @return list of events in the category
     */
    public List<Event> getEventsByCategory(String category) {
        return eventRepository.findByCategory(category);
    }

    /**
     * Get events within a date range
     * @param startDate the start date
     * @param endDate the end date
     * @return list of events in the date range
     */
    public List<Event> getEventsBetweenDates(LocalDateTime startDate, LocalDateTime endDate) {
        return eventRepository.findByEventDateBetween(startDate, endDate);
    }

    /**
     * Update an event
     * @param eventId the event id
     * @param event the updated event data
     * @return the updated event
     */
    public Event updateEvent(Long eventId, Event event) {
        Event existingEvent = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));

        if (event.getTitle() != null) {
            existingEvent.setTitle(event.getTitle());
        }
        if (event.getDescription() != null) {
            existingEvent.setDescription(event.getDescription());
        }
        if (event.getEventDate() != null) {
            existingEvent.setEventDate(event.getEventDate());
        }
        if (event.getLocation() != null) {
            existingEvent.setLocation(event.getLocation());
        }
        if (event.getCapacity() != null) {
            existingEvent.setCapacity(event.getCapacity());
        }
        if (event.getCategory() != null) {
            existingEvent.setCategory(event.getCategory());
        }
        if (event.getStatus() != null) {
            existingEvent.setStatus(event.getStatus());
        }
        if (event.getOrganizer() != null) {
            existingEvent.setOrganizer(event.getOrganizer());
        }

        existingEvent.setUpdatedAt(LocalDateTime.now());
        return eventRepository.save(existingEvent);
    }

    /**
     * Delete an event
     * @param eventId the event id
     */
    public void deleteEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
        eventRepository.delete(event);
    }

    /**
     * Check if event has available capacity
     * @param eventId the event id
     * @return true if capacity is available
     */
    public boolean hasAvailableCapacity(Long eventId) {
        return eventRepository.hasAvailableCapacity(eventId);
    }

    /**
     * Get remaining capacity for an event
     * @param eventId the event id
     * @return remaining capacity
     */
    public Integer getRemainingCapacity(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
        return event.getCapacity() - event.getRegisteredCount();
    }

    /**
     * Increment registered count for an event
     * @param eventId the event id
     */
    public void incrementRegisteredCount(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
        event.setRegisteredCount(event.getRegisteredCount() + 1);
        eventRepository.save(event);
    }

    /**
     * Decrement registered count for an event
     * @param eventId the event id
     */
    public void decrementRegisteredCount(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
        if (event.getRegisteredCount() > 0) {
            event.setRegisteredCount(event.getRegisteredCount() - 1);
            eventRepository.save(event);
        }
    }

    /**
     * Update event status
     * @param eventId the event id
     * @param status the new status
     */
    public void updateEventStatus(Long eventId, String status) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
        event.setStatus(status);
        event.setUpdatedAt(LocalDateTime.now());
        eventRepository.save(event);
    }
}
