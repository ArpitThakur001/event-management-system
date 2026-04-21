package com.eventmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Event Entity representing an event in the system
 * Stores event details including title, description, date, location, and capacity
 */
@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    /**
     * Unique identifier for the event
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    /**
     * Event title/name
     */
    @NotBlank(message = "Event title cannot be blank")
    @Column(nullable = false, length = 200)
    private String title;

    /**
     * Detailed description of the event
     */
    @NotBlank(message = "Event description cannot be blank")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    /**
     * Event date and time
     */
    @NotNull(message = "Event date cannot be null")
    @Column(nullable = false)
    private java.time.LocalDateTime eventDate;

    /**
     * Event location/venue
     */
    @NotBlank(message = "Event location cannot be blank")
    @Column(nullable = false, length = 255)
    private String location;

    /**
     * Maximum capacity of the event
     */
    @NotNull(message = "Capacity cannot be null")
    @Positive(message = "Capacity must be greater than 0")
    @Column(nullable = false)
    private Integer capacity;

    /**
     * Event category (e.g., Conference, Workshop, Seminar, etc.)
     */
    @Column(length = 100)
    private String category;

    /**
     * Current number of registered participants
     */
    @Column(nullable = false)
    private Integer registeredCount = 0;

    /**
     * Event status (UPCOMING, ONGOING, COMPLETED)
     */
    @Column(length = 50)
    private String status = "UPCOMING";

    /**
     * Event organizer/admin name
     */
    @Column(length = 100)
    private String organizer;

    /**
     * Event creation timestamp
     */
    @Column(nullable = false, updatable = false)
    private java.time.LocalDateTime createdAt = java.time.LocalDateTime.now();

    /**
     * Event last update timestamp
     */
    @Column(nullable = false)
    private java.time.LocalDateTime updatedAt = java.time.LocalDateTime.now();

    /**
     * Constructor for creating a new event
     */
    public Event(String title, String description, java.time.LocalDateTime eventDate, 
                 String location, Integer capacity) {
        this.title = title;
        this.description = description;
        this.eventDate = eventDate;
        this.location = location;
        this.capacity = capacity;
        this.createdAt = java.time.LocalDateTime.now();
        this.updatedAt = java.time.LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Event{" +
                "eventId=" + eventId +
                ", title='" + title + '\'' +
                ", eventDate=" + eventDate +
                ", location='" + location + '\'' +
                ", capacity=" + capacity +
                ", registeredCount=" + registeredCount +
                ", status='" + status + '\'' +
                '}';
    }
}
