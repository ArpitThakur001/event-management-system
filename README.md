# Online Event Management System

A complete full-stack web application for managing events digitally.

## Technology Stack

- **Backend:** Java 17, Spring Boot 3.2.0
- **Database:** MySQL 8.0
- **ORM:** Spring Data JPA / Hibernate
- **Frontend:** HTML5, CSS3, JavaScript (Vanilla)
- **Build Tool:** Apache Maven
- **Architecture:** MVC Pattern

## Quick Start

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven 3.8.0+

### Installation

1. **Create Database**
   ```bash
   mysql -u root -p < DATABASE_SCHEMA.sql
   ```

2. **Update Configuration**
   - Edit `src/main/resources/application.properties`
   - Set MySQL credentials

3. **Build Project**
   ```bash
   mvn clean install
   ```

4. **Run Application**
   ```bash
   mvn spring-boot:run
   ```

5. **Access Application**
   - Frontend: http://localhost:8080
   - API: http://localhost:8080/api

## Project Structure

```
src/main/
├── java/com/eventmanagement/
│   ├── controller/       # REST API Controllers
│   ├── service/          # Business Logic
│   ├── repository/       # Database Access
│   └── model/            # JPA Entities
├── resources/
│   ├── templates/        # HTML Pages
│   └── static/
│       ├── css/          # Stylesheets
│       ├── js/           # JavaScript
│       └── uploads/      # Media Files
```

## Features

### User Features
- User registration and login
- Browse available events
- Register for events
- View event details
- Manage registrations

### Admin Features
- Create and manage events
- View event registrations
- Upload event photos and videos
- Track attendance
- Generate event reports
- Month-wise event records

## API Endpoints

### Users
- `POST /api/users/register` - Register new user
- `POST /api/users/login` - User login
- `GET /api/users/{id}` - Get user details
- `PUT /api/users/{id}` - Update user

### Events
- `POST /api/events` - Create event (Admin)
- `GET /api/events` - Get all events
- `GET /api/events/{id}` - Get event details
- `GET /api/events/upcoming` - Get upcoming events
- `GET /api/events/past` - Get past events
- `PUT /api/events/{id}` - Update event (Admin)
- `DELETE /api/events/{id}` - Delete event (Admin)

### Registrations
- `POST /api/registrations` - Register for event
- `GET /api/registrations/user/{userId}` - Get user registrations
- `GET /api/registrations/event/{eventId}` - Get event registrations
- `DELETE /api/registrations/{id}` - Cancel registration

### Media
- `POST /api/media/upload` - Upload media (Admin)
- `GET /api/media/event/{eventId}` - Get event media
- `GET /api/media/event/{eventId}/photos` - Get event photos
- `DELETE /api/media/{id}` - Delete media (Admin)

## Database Schema

### Tables
- **users** - User accounts
- **events** - Event details
- **registrations** - User event registrations
- **event_media** - Event photos and videos

## Documentation

- [API_DOCUMENTATION.md](API_DOCUMENTATION.md) - Detailed API reference
- [DATABASE_SCHEMA.sql](DATABASE_SCHEMA.sql) - Database structure
- [SETUP_GUIDE.md](SETUP_GUIDE.md) - Complete installation guide

## Sample Credentials

**Admin Account:**
- Email: `admin@example.com`
- Password: `admin123`

**Regular User:**
- Email: `john@example.com`
- Password: `john123`

## Key Classes

### Models
- `User` - User entity with registration and login
- `Event` - Event details and information
- `Registration` - User-event registration mapping
- `EventMedia` - Event photos and videos

### Services
- `UserService` - User business logic
- `EventService` - Event management logic
- `RegistrationService` - Registration handling
- `EventMediaService` - Media management

### Controllers
- `UserController` - User REST endpoints
- `EventController` - Event REST endpoints
- `RegistrationController` - Registration REST endpoints
- `EventMediaController` - Media REST endpoints

### Repositories
- `UserRepository` - User database access
- `EventRepository` - Event database access
- `RegistrationRepository` - Registration database access
- `EventMediaRepository` - Media database access

## Features Implemented

✅ User Registration and Authentication
✅ Event Creation and Management
✅ Event Registration System
✅ Capacity Tracking
✅ Media Upload (Photos/Videos)
✅ Month-wise Event Records
✅ Admin Dashboard
✅ Role-based Access Control
✅ Responsive Design
✅ RESTful API
✅ Database Persistence
✅ CORS Support

## Configuration Files

- `pom.xml` - Maven dependencies
- `application.properties` - Spring Boot configuration
- `DATABASE_SCHEMA.sql` - Database setup

## Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- MySQL Connector
- Lombok
- Apache Commons IO
- Spring Boot DevTools

## Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=UserServiceTest
```

## Building JAR

```bash
# Build executable JAR
mvn clean package

# Run JAR
java -jar target/event-management-system-1.0.0.jar
```

## Logging

Application logs are configured in `application.properties`:
- Root level: INFO
- Application level: DEBUG
- Web level: INFO

## Error Handling

- Global exception handling for REST endpoints
- Meaningful error messages
- HTTP status codes (200, 201, 400, 404, 500)

## Future Enhancements

-  Email notification system
- Mobile app (iOS/Android)
- Payment integration
- Advanced analytics
- Social media integration
- QR code check-in
- Event feedback system

## Troubleshooting

### MySQL Connection Issues
- Verify MySQL is running
- Check DATABASE_SCHEMA.sql is executed
- Verify credentials in application.properties

### Port Already in Use
- Change port in application.properties: `server.port=8081`
- Or kill process using port 8080

### File Upload Issues
- Ensure `uploads` directory exists
- Check write permissions
- Verify file size limits

## Security Notes

- Passwords stored as plain text (implement BCrypt in production)
- No JWT tokens (implement for security)
- CORS enabled for all origins (restrict in production)
- Admin credentials in sample data (change in production)

## Version

**v1.0.0** - Initial Release (2024)

## Author

Built as a comprehensive university project demonstrating:
- Full-stack development
- MVC architecture
- RESTful API design
- Database design
- Frontend-backend integration

## License

Educational Project - Use for learning purposes

---

For detailed information, see:
- [SETUP_GUIDE.md](SETUP_GUIDE.md)
- [API_DOCUMENTATION.md](API_DOCUMENTATION.md)
- [DATABASE_SCHEMA.sql](DATABASE_SCHEMA.sql)
