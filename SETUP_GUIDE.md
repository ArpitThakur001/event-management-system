# Online Event Management System - Setup and Installation Guide

## Project Overview
A full-stack web application for managing events digitally, built with Java Spring Boot, MySQL, HTML, CSS, and JavaScript.

---

## System Requirements

- **Java Development Kit (JDK):** Java 17 or higher
- **Apache Maven:** 3.8.0 or higher
- **MySQL Server:** 8.0 or higher
- **Web Browser:** Chrome, Firefox, Safari, or Edge (latest versions)
- **IDE:** IntelliJ IDEA or Eclipse (optional but recommended)

---

## Installation Steps

### Step 1: Install Required Software

#### Install Java 17
1. Download from [oracle.com](https://www.oracle.com/java/technologies/downloads/)
2. Install and set JAVA_HOME environment variable
3. Verify: `java -version`

#### Install Maven
1. Download from [maven.apache.org](https://maven.apache.org/download.cgi)
2. Extract and set M2_HOME environment variable
3. Verify: `mvn -version`

#### Install MySQL
1. Download from [mysql.com](https://dev.mysql.com/downloads/mysql/)
2. Install and start MySQL server
3. Create a root user with password

---

### Step 2: Clone/Download the Project

```bash
# Navigate to your projects directory
cd path/to/your/projects

# The project should be at: c:\Users\Arpit\Music\event management system
```

---

### Step 3: Create the Database

1. **Open MySQL Command Line or MySQL Workbench**

2. **Create the database and tables:**
```bash
# Login to MySQL
mysql -u root -p

# Run the SQL script
source path/to/DATABASE_SCHEMA.sql

# Or copy and paste the contents of DATABASE_SCHEMA.sql
```

3. **Verify the database was created:**
```sql
USE event_management_db;
SHOW TABLES;
```

---

### Step 4: Configure Application Properties

Edit `src/main/resources/application.properties`:

```properties
# Update MySQL credentials
spring.datasource.username=root
spring.datasource.password=your_mysql_password

# Update database URL if needed
spring.datasource.url=jdbc:mysql://localhost:3306/event_management_db
```

---

### Step 5: Build the Project

```bash
# Navigate to project directory
cd "event management system"

# Build the project using Maven
mvn clean install

# Or just package it
mvn clean package
```

---

### Step 6: Run the Application

#### Option A: Using Maven
```bash
mvn spring-boot:run
```

#### Option B: Using Java
```bash
java -jar target/event-management-system-1.0.0.jar
```

#### Option C: Using IDE
- Open the project in IntelliJ IDEA or Eclipse
- Right-click on `EventManagementApplication.java`
- Click "Run"

---

### Step 7: Access the Application

1. **Backend API:** `http://localhost:8080/api`
2. **Frontend:** `http://localhost:8080`

---

## Project Structure

```
event-management-system/
│
├── src/
│   └── main/
│       ├── java/com/eventmanagement/
│       │   ├── EventManagementApplication.java
│       │   ├── controller/
│       │   │   ├── UserController.java
│       │   │   ├── EventController.java
│       │   │   ├── RegistrationController.java
│       │   │   └── EventMediaController.java
│       │   ├── service/
│       │   │   ├── UserService.java
│       │   │   ├── EventService.java
│       │   │   ├── RegistrationService.java
│       │   │   └── EventMediaService.java
│       │   ├── repository/
│       │   │   ├── UserRepository.java
│       │   │   ├── EventRepository.java
│       │   │   ├── RegistrationRepository.java
│       │   │   └── EventMediaRepository.java
│       │   ├── model/
│       │   │   ├── User.java
│       │   │   ├── Event.java
│       │   │   ├── Registration.java
│       │   │   └── EventMedia.java
│       │   └── config/
│       │       └── WebConfig.java
│       └── resources/
│           ├── application.properties
│           ├── templates/
│           │   ├── index.html
│           │   ├── register.html
│           │   ├── login.html
│           │   ├── events.html
│           │   └── admin.html
│           └── static/
│               ├── css/
│               │   └── style.css
│               ├── js/
│               │   ├── main.js
│               │   ├── register.js
│               │   ├── login.js
│               │   ├── events.js
│               │   └── admin.js
│               └── uploads/ (for media files)
│
├── pom.xml (Maven configuration)
├── DATABASE_SCHEMA.sql
└── API_DOCUMENTATION.md
```

---

## Key Features

### User Module
- User registration and authentication
- User profile management
- Password change functionality
- Role-based access control (USER, ADMIN)

### Event Management
- Create, read, update, delete events (CRUD)
- Event categorization
- Search and filter events
- Event availability tracking
- Capacity management

### Event Registration
- Register for events
- Cancel registrations
- View registered events
- Check registration status

### Event Media Management
- Upload photos and videos
- Organize media month-wise
- Delete media files
- Event-specific media gallery

### Admin Dashboard
- Manage all events
- View registrations
- Upload event media
- Mark attendance
- Generate reports

---

## Usage Guide

### For Regular Users

1. **Register:** Click on "Register" and create an account
2. **Login:** Use your credentials to log in
3. **Browse Events:** View all available events on the Events page
4. **Register for Events:** Click on an event and register
5. **View Registrations:** Check your registered events

### For Administrators

1. **Login:** Use admin credentials to log in
2. **Create Event:** Go to Admin Dashboard → Create Event tab
3. **Manage Events:** Edit or delete existing events
4. **View Registrations:** See who registered for each event
5. **Upload Media:** Add photos/videos to events
6. **Mark Attendance:** Record attendance for participants

---

## API Testing

### Using cURL

```bash
# Register a new user
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@example.com","password":"test123"}'

# Login
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"test123"}'

# Get all events
curl http://localhost:8080/api/events

# Create an event (requires auth)
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{"title":"New Event","description":"Event desc","eventDate":"2024-05-15T10:00:00","location":"NYC","capacity":100}'
```

### Using Postman

1. Import the API_DOCUMENTATION.md requests into Postman
2. Set up an environment with BASE_URL = http://localhost:8080/api
3. Test each endpoint

---

## Troubleshooting

### Issue: "Connection refused" when trying to connect to MySQL
**Solution:**
```bash
# Check if MySQL is running
# Windows: Services → MySQL80 should be running
# Linux/Mac: sudo systemctl status mysql
# Start MySQL if not running
```

### Issue: "Cannot create tables" error
**Solution:**
- Ensure database is created: `CREATE DATABASE event_management_db;`
- Check user permissions: `GRANT ALL PRIVILEGES ON event_management_db.* TO 'root'@'localhost';`

### Issue: Application won't start - Port 8080 in use
**Solution:**
```bash
# Change port in application.properties
server.port=8081

# Or kill the process using port 8080
# Windows: netstat -ano | findstr :8080
# Linux/Mac: lsof -i :8080
```

### Issue: File uploads not working
**Solution:**
- Ensure uploads directory exists: `src/main/resources/static/uploads/`
- Check file upload size limit in application.properties
- Verify write permissions on the upload directory

---

## Advanced Configuration

### Enable HTTPS
```properties
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=changeit
server.ssl.key-store-type=PKCS12
```

### Increase File Upload Size
```properties
spring.servlet.multipart.max-file-size=50MB
spring.servlet.multipart.max-request-size=50MB
```

### Enable Debug Logging
```properties
logging.level.com.eventmanagement=DEBUG
logging.level.org.springframework.web=DEBUG
```

---

## Database Backup and Restore

### Backup
```bash
mysqldump -u root -p event_management_db > backup.sql
```

### Restore
```bash
mysql -u root -p event_management_db < backup.sql
```

---

## Production Deployment

1. **Update application.properties** for production environment
2. **Use environment variables** for sensitive data (passwords, API keys)
3. **Enable HTTPS** and configure SSL certificates
4. **Set up database replication** for high availability
5. **Configure logging** and monitoring
6. **Implement rate limiting** and security headers
7. **Use a load balancer** if needed

---

## Security Recommendations

1. **Encrypt passwords** using BCrypt (implement in future version)
2. **Use JWT tokens** for API authentication
3. **Implement CORS** properly for specific domains
4. **Add input validation** and sanitization
5. **Enable database user permissions** (principle of least privilege)
6. **Use environment variables** for configuration
7. **Implement audit logging** for admin actions
8. **Regular security updates** for dependencies

---

## Future Enhancements

- Email notifications for event updates
- SMS notifications for registrations
- Payment integration for paid events
- Mobile application (iOS/Android)
- Advanced analytics and reporting
- Event feedback and rating system
- Social media integration
- Automated reminder emails
- QR code check-in

---

## Support and Contact

For issues or questions, refer to:
- API_DOCUMENTATION.md for API details
- DATABASE_SCHEMA.sql for database structure
- Code comments for implementation details

---

## License

This project is created for educational purposes.

---

## Version History

- **v1.0.0** (2024-01-15): Initial release with core features

---

## Conclusion

This Event Management System provides a complete solution for organizing and managing events digitally. With a user-friendly interface and powerful admin dashboard, it simplifies event management and enhances user experience.

For detailed API documentation, refer to [API_DOCUMENTATION.md](API_DOCUMENTATION.md).
