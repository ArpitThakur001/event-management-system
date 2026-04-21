package com.eventmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Registration Entity representing a user's registration for an event
 * Maintains many-to-many relationship between users and events
 */
@Entity
@Table(name = "registrations", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "event_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Registration {

    /**
     * Unique identifier for the registration
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long registrationId;

    /**
     * Reference to the user who registered
     */
    @NotNull(message = "User cannot be null")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /**
     * Reference to the event being registered for
     */
    @NotNull(message = "Event cannot be null")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    /**
     * Registration date and time
     */
    @Column(nullable = false, updatable = false)
    private java.time.LocalDateTime registrationDate = java.time.LocalDateTime.now();

    /**
     * Registration status (CONFIRMED, CANCELLED, ATTENDED)
     */
    @Column(nullable = false, length = 50)
    private String status = "CONFIRMED";

    /**
     * Additional notes or comments for the registration
     */
    @Column(columnDefinition = "TEXT")
    private String notes;

    /**
     * Constructor for creating a new registration
     */
    public Registration(User user, Event event) {
        this.user = user;
        this.event = event;
        this.registrationDate = java.time.LocalDateTime.now();
        this.status = "CONFIRMED";
    }

    @Override
    public String toString() {
        return "Registration{" +
                "registrationId=" + registrationId +
                ", user=" + (user != null ? user.getName() : "null") +
                ", event=" + (event != null ? event.getTitle() : "null") +
                ", registrationDate=" + registrationDate +
                ", status='" + status + '\'' +
                '}';
    }
}
