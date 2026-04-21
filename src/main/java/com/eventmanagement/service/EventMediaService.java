package com.eventmanagement.service;

import com.eventmanagement.model.EventMedia;
import com.eventmanagement.model.Event;
import com.eventmanagement.repository.EventMediaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service layer for EventMedia entity
 * Handles all business logic related to event media (photos and videos)
 */
@Service
@RequiredArgsConstructor
@Transactional
public class EventMediaService {

    private final EventMediaRepository eventMediaRepository;

    @Value("${file.upload.dir:uploads/}")
    private String uploadDir;

    /**
     * Upload media file for an event
     * @param event the event
     * @param file the file to upload
     * @param fileType the type of file (PHOTO, VIDEO)
     * @param mediaName the media name
     * @return the saved media
     * @throws IOException if file upload fails
     */
    public EventMedia uploadMedia(Event event, MultipartFile file, String fileType, String mediaName) throws IOException {
        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate unique filename
        String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(filename);

        // Save file
        Files.copy(file.getInputStream(), filePath);

        // Create media object
        EventMedia media = new EventMedia();
        media.setEvent(event);
        media.setFileType(fileType);
        media.setFilePath("/uploads/" + filename);
        media.setMediaName(mediaName != null ? mediaName : file.getOriginalFilename());
        media.setFileSize(file.getSize());
        media.setUploadDate(LocalDateTime.now());
        media.setMonthYear(YearMonth.now().toString());

        return eventMediaRepository.save(media);
    }

    /**
     * Get all media for an event
     * @param event the event
     * @return list of media files
     */
    public List<EventMedia> getEventMedia(Event event) {
        return eventMediaRepository.findByEvent(event);
    }

    /**
     * Get all photos for an event
     * @param eventId the event id
     * @return list of photos
     */
    public List<EventMedia> getEventPhotos(Long eventId) {
        return eventMediaRepository.findByEventEventIdAndFileType(eventId, "PHOTO");
    }

    /**
     * Get all videos for an event
     * @param eventId the event id
     * @return list of videos
     */
    public List<EventMedia> getEventVideos(Long eventId) {
        return eventMediaRepository.findByEventEventIdAndFileType(eventId, "VIDEO");
    }

    /**
     * Get all media of a specific type for an event
     * @param event the event
     * @param fileType the file type
     * @return list of media files
     */
    public List<EventMedia> getMediaByType(Event event, String fileType) {
        return eventMediaRepository.findByEventAndFileType(event, fileType);
    }

    /**
     * Get media by ID
     * @param mediaId the media id
     * @return Optional containing the media
     */
    public Optional<EventMedia> getMediaById(Long mediaId) {
        return eventMediaRepository.findById(mediaId);
    }

    /**
     * Get all media uploaded in a specific month
     * @param monthYear the month in YYYY-MM format
     * @return list of media files
     */
    public List<EventMedia> getMediaByMonth(String monthYear) {
        return eventMediaRepository.findByMonthYear(monthYear);
    }

    /**
     * Get media for an event in a specific month
     * @param eventId the event id
     * @param monthYear the month in YYYY-MM format
     * @return list of media files
     */
    public List<EventMedia> getEventMediaByMonth(Long eventId, String monthYear) {
        return eventMediaRepository.findByEventEventIdAndMonthYear(eventId, monthYear);
    }

    /**
     * Delete media file
     * @param mediaId the media id
     * @throws IOException if file deletion fails
     */
    public void deleteMedia(Long mediaId) throws IOException {
        EventMedia media = eventMediaRepository.findById(mediaId)
                .orElseThrow(() -> new RuntimeException("Media not found with id: " + mediaId));

        // Delete file from disk
        try {
            Path filePath = Paths.get(media.getFilePath());
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new IOException("Failed to delete media file: " + e.getMessage());
        }

        // Delete from database
        eventMediaRepository.delete(media);
    }

    /**
     * Get all media
     * @return list of all media
     */
    public List<EventMedia> getAllMedia() {
        return eventMediaRepository.findAll();
    }

    /**
     * Generate month-wise report of event media
     * @param eventId the event id
     * @return list of media grouped by month
     */
    public List<EventMedia> getMonthWiseMediaReport(Long eventId) {
        return eventMediaRepository.findByEventEventIdAndMonthYear(eventId, YearMonth.now().toString());
    }
}
