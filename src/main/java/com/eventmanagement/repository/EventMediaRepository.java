package com.eventmanagement.repository;

import com.eventmanagement.model.EventMedia;
import com.eventmanagement.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for EventMedia entity
 * Provides database access methods for EventMedia
 */
@Repository
public interface EventMediaRepository extends JpaRepository<EventMedia, Long> {

    /**
     * Find all media for a specific event
     * @param event the event
     * @return list of media files for the event
     */
    List<EventMedia> findByEvent(Event event);

    /**
     * Find all media of a specific type for an event
     * @param event the event
     * @param fileType the file type (PHOTO, VIDEO)
     * @return list of media files of the specified type
     */
    List<EventMedia> findByEventAndFileType(Event event, String fileType);

    /**
     * Find all photos for an event
     * @param eventId the event id
     * @return list of photo files
     */
    List<EventMedia> findByEventEventIdAndFileType(Long eventId, String fileType);

    /**
     * Find all media uploaded in a specific month
     * @param monthYear the month in YYYY-MM format
     * @return list of media files uploaded in that month
     */
    List<EventMedia> findByMonthYear(String monthYear);

    /**
     * Find all media by event id grouped by month
     * @param eventId the event id
     * @param monthYear the month in YYYY-MM format
     * @return list of media files for the month
     */
    List<EventMedia> findByEventEventIdAndMonthYear(Long eventId, String monthYear);
}
