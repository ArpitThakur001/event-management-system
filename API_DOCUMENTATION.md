# Event Management System - API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication
Currently, the API uses localStorage on the frontend to store user information after login. In production, implement JWT tokens or OAuth2.

---

## 1. USER ENDPOINTS

### 1.1 User Registration
**Endpoint:** `POST /users/register`

**Request Body:**
```json
{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": "1234567890",
    "address": "123 Main St",
    "role": "USER"
}
```

**Response:**
```json
{
    "message": "User registered successfully",
    "user": {
        "userId": 1,
        "name": "John Doe",
        "email": "john@example.com",
        "role": "USER",
        "createdAt": "2024-01-15T10:30:00"
    }
}
```

---

### 1.2 User Login
**Endpoint:** `POST /users/login`

**Request Body:**
```json
{
    "email": "john@example.com",
    "password": "password123"
}
```

**Response:**
```json
{
    "message": "Login successful",
    "user": {
        "userId": 1,
        "name": "John Doe",
        "email": "john@example.com",
        "role": "USER"
    }
}
```

---

### 1.3 Get User by ID
**Endpoint:** `GET /users/{id}`

**Response:**
```json
{
    "userId": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "USER",
    "phone": "1234567890",
    "address": "123 Main St"
}
```

---

### 1.4 Get All Users
**Endpoint:** `GET /users`

**Response:**
```json
[
    {
        "userId": 1,
        "name": "John Doe",
        "email": "john@example.com",
        "role": "USER"
    },
    {
        "userId": 2,
        "name": "Admin User",
        "email": "admin@example.com",
        "role": "ADMIN"
    }
]
```

---

### 1.5 Update User
**Endpoint:** `PUT /users/{id}`

**Request Body:**
```json
{
    "name": "John Smith",
    "phone": "9876543210",
    "address": "456 Oak Ave"
}
```

---

### 1.6 Change Password
**Endpoint:** `POST /users/{id}/change-password`

**Request Body:**
```json
{
    "oldPassword": "password123",
    "newPassword": "newPassword456"
}
```

---

### 1.7 Delete User
**Endpoint:** `DELETE /users/{id}`

---

### 1.8 Promote to Admin
**Endpoint:** `POST /users/{id}/promote`

---

## 2. EVENT ENDPOINTS

### 2.1 Create Event (Admin Only)
**Endpoint:** `POST /events`

**Request Body:**
```json
{
    "title": "Spring Tech Conference",
    "description": "Annual technology conference featuring industry leaders",
    "eventDate": "2024-05-15T09:00:00",
    "location": "Convention Center, New York",
    "capacity": 500,
    "category": "Conference",
    "organizer": "Tech Corp"
}
```

**Response:**
```json
{
    "message": "Event created successfully",
    "event": {
        "eventId": 1,
        "title": "Spring Tech Conference",
        "eventDate": "2024-05-15T09:00:00",
        "location": "Convention Center, New York",
        "capacity": 500,
        "registeredCount": 0,
        "status": "UPCOMING"
    }
}
```

---

### 2.2 Get Event by ID
**Endpoint:** `GET /events/{id}`

**Response:**
```json
{
    "eventId": 1,
    "title": "Spring Tech Conference",
    "description": "Annual technology conference",
    "eventDate": "2024-05-15T09:00:00",
    "location": "Convention Center, New York",
    "capacity": 500,
    "category": "Conference",
    "registeredCount": 45,
    "status": "UPCOMING",
    "organizer": "Tech Corp"
}
```

---

### 2.3 Get All Events
**Endpoint:** `GET /events`

---

### 2.4 Get Upcoming Events
**Endpoint:** `GET /events/upcoming`

---

### 2.5 Get Past Events
**Endpoint:** `GET /events/past`

---

### 2.6 Get Events by Status
**Endpoint:** `GET /events/status/{status}`

Example: `GET /events/status/UPCOMING`

---

### 2.7 Get Events by Location
**Endpoint:** `GET /events/location/{location}`

---

### 2.8 Get Events by Category
**Endpoint:** `GET /events/category/{category}`

---

### 2.9 Get Events Between Date Range
**Endpoint:** `GET /events/date-range?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59`

---

### 2.10 Update Event (Admin Only)
**Endpoint:** `PUT /events/{id}`

**Request Body:**
```json
{
    "title": "Updated Event Title",
    "description": "Updated description",
    "eventDate": "2024-05-20T09:00:00",
    "capacity": 600
}
```

---

### 2.11 Delete Event (Admin Only)
**Endpoint:** `DELETE /events/{id}`

---

### 2.12 Check Event Availability
**Endpoint:** `GET /events/{id}/availability`

**Response:**
```json
{
    "eventId": 1,
    "title": "Spring Tech Conference",
    "capacity": 500,
    "registeredCount": 45,
    "availableCapacity": 455,
    "hasCapacity": true
}
```

---

### 2.13 Update Event Status
**Endpoint:** `PATCH /events/{id}/status`

**Request Body:**
```json
{
    "status": "COMPLETED"
}
```

---

## 3. REGISTRATION ENDPOINTS

### 3.1 Register for Event
**Endpoint:** `POST /registrations`

**Request Body:**
```json
{
    "userId": 1,
    "eventId": 1
}
```

**Response:**
```json
{
    "message": "Registered successfully",
    "registration": {
        "registrationId": 1,
        "user": {
            "userId": 1,
            "name": "John Doe"
        },
        "event": {
            "eventId": 1,
            "title": "Spring Tech Conference"
        },
        "registrationDate": "2024-01-15T10:30:00",
        "status": "CONFIRMED"
    }
}
```

---

### 3.2 Get Registration by ID
**Endpoint:** `GET /registrations/{id}`

---

### 3.3 Get User Registrations
**Endpoint:** `GET /registrations/user/{userId}`

---

### 3.4 Get Event Registrations
**Endpoint:** `GET /registrations/event/{eventId}`

---

### 3.5 Get Confirmed Registrations
**Endpoint:** `GET /registrations/event/{eventId}/confirmed`

---

### 3.6 Check if User Registered
**Endpoint:** `GET /registrations/check?userId={userId}&eventId={eventId}`

**Response:**
```json
{
    "isRegistered": true
}
```

---

### 3.7 Cancel Registration
**Endpoint:** `DELETE /registrations/{id}`

---

### 3.8 Update Registration Status
**Endpoint:** `PATCH /registrations/{id}/status`

**Request Body:**
```json
{
    "status": "ATTENDED"
}
```

---

### 3.9 Get Registration Count
**Endpoint:** `GET /registrations/event/{eventId}/count`

**Response:**
```json
{
    "eventId": 1,
    "registrationCount": 45
}
```

---

## 4. MEDIA ENDPOINTS

### 4.1 Upload Media
**Endpoint:** `POST /media/upload?eventId={eventId}&fileType={fileType}&mediaName={mediaName}`

**Request:** Form Data (multipart/form-data)
- `file`: The media file (image or video)
- `eventId`: Event ID (query parameter)
- `fileType`: PHOTO or VIDEO (query parameter)
- `mediaName`: Optional media name (query parameter)

**Response:**
```json
{
    "message": "Media uploaded successfully",
    "media": {
        "mediaId": 1,
        "event": {
            "eventId": 1
        },
        "fileType": "PHOTO",
        "filePath": "/uploads/uuid_filename.jpg",
        "mediaName": "Event Opening",
        "uploadDate": "2024-01-15T10:30:00",
        "monthYear": "2024-01"
    }
}
```

---

### 4.2 Get Event Media
**Endpoint:** `GET /media/event/{eventId}`

---

### 4.3 Get Event Photos
**Endpoint:** `GET /media/event/{eventId}/photos`

---

### 4.4 Get Event Videos
**Endpoint:** `GET /media/event/{eventId}/videos`

---

### 4.5 Get Media by ID
**Endpoint:** `GET /media/{id}`

---

### 4.6 Get Media by Month
**Endpoint:** `GET /media/month/{monthYear}`

Example: `GET /media/month/2024-01`

---

### 4.7 Get Event Media by Month
**Endpoint:** `GET /media/event/{eventId}/month/{monthYear}`

---

### 4.8 Delete Media (Admin Only)
**Endpoint:** `DELETE /media/{id}`

---

### 4.9 Get All Media
**Endpoint:** `GET /media`

---

### 4.10 Get Month-wise Report
**Endpoint:** `GET /media/event/{eventId}/report`

---

## Status Codes

- `200 OK`: Request successful
- `201 CREATED`: Resource created successfully
- `400 BAD REQUEST`: Invalid request format or validation error
- `401 UNAUTHORIZED`: Authentication required
- `404 NOT FOUND`: Resource not found
- `500 INTERNAL SERVER ERROR`: Server error

---

## Error Response Format

```json
{
    "error": "Error description"
}
```

---

## Example cURL Commands

### Register User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### Create Event
```bash
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Tech Conference",
    "description": "Annual tech conference",
    "eventDate": "2024-05-15T09:00:00",
    "location": "New York",
    "capacity": 500
  }'
```

### Register for Event
```bash
curl -X POST http://localhost:8080/api/registrations \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "eventId": 1
  }'
```

### Upload Media
```bash
curl -X POST "http://localhost:8080/api/media/upload?eventId=1&fileType=PHOTO&mediaName=Opening Ceremony" \
  -F "file=@/path/to/image.jpg"
```

---

## Notes

1. Ensure MySQL server is running with the database created
2. Update `application.properties` with correct database credentials
3. The API runs on port 8080 by default
4. All timestamps are in ISO 8601 format
5. File uploads are stored in the configured upload directory
6. Maximum file size for uploads: 10MB (configurable)
