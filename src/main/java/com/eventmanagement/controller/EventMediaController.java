package com.eventmanagement.controller;

import com.eventmanagement.model.EventMedia;
import com.eventmanagement.service.EventMediaService;
import com.eventmanagement.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * REST Controller for Event Media operations
 * Handles API endpoints for uploading, retrieving, and managing event media
 */
@RestController
@RequestMapping("/media")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EventMediaController {

    private final EventMediaService eventMediaService;
    private final EventService eventService;

    /**
     * Upload media file for an event
     * POST /api/media/upload?eventId={eventId}&fileType={fileType}&mediaName={mediaName}
     */
    @PostMapping("/upload")
    public ResponseEntity<?> uploadMedia(
            @RequestParam Long eventId,
            @RequestParam String fileType,
            @RequestParam(required = false) String mediaName,
            @RequestPart("file") MultipartFile file) {
        try {
            var event = eventService.getEventById(eventId);
            if (event.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Event not found"));
            }

            EventMedia media = eventMediaService.uploadMedia(event.get(), file, fileType, mediaName);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of("message", "Media uploaded successfully", "media", media));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "File upload failed: " + e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get all media for an event
     * GET /api/media/event/{eventId}
     */
    @GetMapping("/event/{eventId}")
    public ResponseEntity<?> getEventMedia(@PathVariable Long eventId) {
        try {
            var event = eventService.getEventById(eventId);
            if (event.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Event not found"));
            }
            List<EventMedia> media = eventMediaService.getEventMedia(event.get());
            return ResponseEntity.ok(media);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get all photos for an event
     * GET /api/media/event/{eventId}/photos
     */
    @GetMapping("/event/{eventId}/photos")
    public ResponseEntity<?> getEventPhotos(@PathVariable Long eventId) {
        try {
            List<EventMedia> photos = eventMediaService.getEventPhotos(eventId);
            return ResponseEntity.ok(photos);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get all videos for an event
     * GET /api/media/event/{eventId}/videos
     */
    @GetMapping("/event/{eventId}/videos")
    public ResponseEntity<?> getEventVideos(@PathVariable Long eventId) {
        try {
            List<EventMedia> videos = eventMediaService.getEventVideos(eventId);
            return ResponseEntity.ok(videos);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get media by ID
     * GET /api/media/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getMediaById(@PathVariable Long id) {
        Optional<EventMedia> media = eventMediaService.getMediaById(id);
        if (media.isPresent()) {
            return ResponseEntity.ok(media.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Media not found"));
        }
    }

    /**
     * Get all media uploaded in a specific month
     * GET /api/media/month/{monthYear}
     */
    @GetMapping("/month/{monthYear}")
    public ResponseEntity<List<EventMedia>> getMediaByMonth(@PathVariable String monthYear) {
        List<EventMedia> media = eventMediaService.getMediaByMonth(monthYear);
        return ResponseEntity.ok(media);
    }

    /**
     * Get media for an event in a specific month
     * GET /api/media/event/{eventId}/month/{monthYear}
     */
    @GetMapping("/event/{eventId}/month/{monthYear}")
    public ResponseEntity<?> getEventMediaByMonth(
            @PathVariable Long eventId,
            @PathVariable String monthYear) {
        try {
            var event = eventService.getEventById(eventId);
            if (event.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Event not found"));
            }
            List<EventMedia> media = eventMediaService.getEventMediaByMonth(eventId, monthYear);
            return ResponseEntity.ok(media);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Delete media file (Admin only)
     * DELETE /api/media/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMedia(@PathVariable Long id) {
        try {
            eventMediaService.deleteMedia(id);
            return ResponseEntity.ok(Map.of("message", "Media deleted successfully"));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to delete media: " + e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get all media
     * GET /api/media
     */
    @GetMapping
    public ResponseEntity<List<EventMedia>> getAllMedia() {
        List<EventMedia> media = eventMediaService.getAllMedia();
        return ResponseEntity.ok(media);
    }

    /**
     * Get month-wise media report for an event
     * GET /api/media/event/{eventId}/report
     */
    @GetMapping("/event/{eventId}/report")
    public ResponseEntity<?> getMonthWiseReport(@PathVariable Long eventId) {
        try {
            var event = eventService.getEventById(eventId);
            if (event.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Event not found"));
            }
            List<EventMedia> report = eventMediaService.getMonthWiseMediaReport(eventId);
            return ResponseEntity.ok(report);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
