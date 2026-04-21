package com.eventmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * EventMedia Entity for storing event media files (photos and videos)
 * Maintains relationship with Event entity
 */
@Entity
@Table(name = "event_media")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EventMedia {

    /**
     * Unique identifier for the media file
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mediaId;

    /**
     * Reference to the event this media belongs to
     */
    @NotNull(message = "Event cannot be null")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    /**
     * Type of media (PHOTO, VIDEO)
     */
    @NotBlank(message = "File type cannot be blank")
    @Column(nullable = false, length = 50)
    private String fileType;

    /**
     * File path or URL of the media
     */
    @NotBlank(message = "File path cannot be blank")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String filePath;

    /**
     * Display name/description for the media
     */
    @Column(length = 255)
    private String mediaName;

    /**
     * File size in bytes
     */
    @Column(nullable = false)
    private Long fileSize;

    /**
     * Upload date and time
     */
    @Column(nullable = false, updatable = false)
    private java.time.LocalDateTime uploadDate = java.time.LocalDateTime.now();

    /**
     * Month-wise categorization (YYYY-MM format)
     * Example: 2024-01 for January 2024
     */
    @Column(length = 10)
    private String monthYear;

    /**
     * Constructor for creating new event media
     */
    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    @Override
    public String toString() {
        return "EventMedia{" +
                "mediaId=" + mediaId +
                ", fileType='" + fileType + '\'' +
                ", filePath='" + filePath + '\'' +
                ", uploadDate=" + uploadDate +
                ", monthYear='" + monthYear + '\'' +
                '}';
    }
}
