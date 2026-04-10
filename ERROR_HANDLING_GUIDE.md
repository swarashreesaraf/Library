# Library Service - Complete Guide

## Table of Contents
1. [Prerequisites and System Requirements](#prerequisites-and-system-requirements)
2. [Technology Stack](#technology-stack)
3. [How to Start the Application](#how-to-start-the-application)
4. [Error Handling Guide](#error-handling-guide)

---

## Prerequisites and System Requirements

### System Requirements
- **Operating System:** Windows, macOS, or Linux
- **RAM:** Minimum 2 GB (4 GB recommended)
- **Disk Space:** Minimum 1 GB for JDK and project dependencies

### Required Software

1. **Java Development Kit (JDK)**
   - **Version Required:** Java 22
   - **Installation:**
     - Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java22) or [OpenJDK](https://openjdk.org/)
     - Set `JAVA_HOME` environment variable
     - Verify installation: `java -version`

2. **Maven**
   - **Version Required:** Maven 3.6 or higher
   - **Installation:**
     - Download from [Apache Maven](https://maven.apache.org/download.cgi)
     - Add Maven `bin` folder to system PATH
     - Verify installation: `mvn --version`

3. **Git (Optional but Recommended)**
   - For version control and cloning repositories
   - Download from [Git Official Website](https://git-scm.com/)

---

## Technology Stack

### Core Framework
| Component | Version | Purpose |
|-----------|---------|---------|
| **Spring Boot** | 3.2.0 | REST API Framework |
| **Java** | 22 | Programming Language |
| **Maven** | 3.6+ | Build Tool |

### Dependencies
| Library | Version | Purpose |
|---------|---------|---------|
| **spring-boot-starter-web** | 3.2.0 | Web & REST support |
| **springdoc-openapi-starter-webmvc-ui** | 2.3.0 | OpenAPI/Swagger UI documentation |

### Build Configuration
```xml
<!-- Java Compiler Settings -->
<maven.compiler.source>22</maven.compiler.source>
<maven.compiler.target>22</maven.compiler.target>
<project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
```

---

## How to Start the Application

### Step 1: Clone or Navigate to Project Directory
```bash
# If cloning from repository
git clone <repository-url>
cd Library

# Or navigate to existing project folder
cd C:\Users\ssaraf6538\OneDrive - Altimetrik Corp\Documents\Library
```

### Step 2: Build the Project
```bash
# Clean and build the project using Maven
mvn clean install
```

**Expected Output:**
```
[INFO] BUILD SUCCESS
[INFO] Total time: XX.XXX s
```

### Step 3: Run the Application

#### Option A: Using Maven (Recommended)
```bash
mvn spring-boot:run
```

#### Option B: Using Java Command
```bash
# Navigate to target directory where JAR is built
java -jar target/Library-1.0-SNAPSHOT.jar
```

#### Option C: Using IDE (IntelliJ IDEA)
1. Open the project in IntelliJ IDEA
2. Right-click on `LibraryServiceApplication.java`
3. Click **Run 'LibraryServiceApplication.main()'**

### Step 4: Verify Application is Running
```bash
# Check if application started successfully
curl http://localhost:8080/api-docs
```

**Expected Response:** JSON with OpenAPI specification

### Step 5: Access Swagger UI (Optional)
Open your browser and navigate to:
```
http://localhost:8080/swagger-ui.html
```

---

## Application Configuration

### Default Configuration
The application runs with the following default settings (from `application.yml`):

```yaml
# Server Configuration
server.port: 8080                    # Application runs on port 8080
server.servlet.context-path: /       # Root context path

# Spring Application Settings
spring.application.name: library-service    # Application name
spring.mvc.throw-exception-if-no-handler-found: true  # Enable 404 handling
spring.web.resources.add-mappings: false    # Disable static resource serving

# Swagger/OpenAPI Configuration
springdoc.api-docs.path: /api-docs          # API documentation endpoint
springdoc.swagger-ui.path: /swagger-ui.html # Swagger UI endpoint
springdoc.swagger-ui.enabled: true          # Enable Swagger UI

# Logging Configuration
logging.level.root: INFO                    # Root logger level
logging.level.com.library: DEBUG            # Library package logger level
logging.pattern.console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"  # Log format
```

### Accessing API Endpoints
```bash
# Base URL
http://localhost:8080/

# API Endpoints
GET  /api/v1/books             # Get all books
POST /api/v1/books             # Create a new book
GET  /api/v1/books/{id}        # Get book by ID
PUT  /api/v1/books/{id}        # Update book
DELETE /api/v1/books/{id}      # Delete book

# Documentation
GET  /api-docs                 # OpenAPI JSON specification
GET  /swagger-ui.html          # Swagger UI (Interactive documentation)
```

---

## Troubleshooting

### Build Failures
**Problem:** `mvn clean install` fails

**Solutions:**
1. Verify Java 22 is installed: `java -version`
2. Verify Maven is installed: `mvn --version`
3. Delete `.m2` repository cache: `mvn clean`
4. Check internet connection for downloading dependencies

### Application Won't Start
**Problem:** Port 8080 already in use

**Solutions:**
```bash
# Option 1: Kill process using port 8080 (Windows PowerShell)
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Option 2: Change port in application.yml
# Change server.port to another port (e.g., 8081)
```

### Java Version Incompatibility
**Problem:** `java.lang.UnsupportedClassVersionError`

**Solution:**
- Ensure Java 22 is your active JDK
- Check JAVA_HOME: `echo %JAVA_HOME%` (Windows) or `echo $JAVA_HOME` (Unix)

---

# Error Handling Guide

## Error Response Format

All errors return a standardized JSON response with the following structure:

```json
{
  "status": 404,
  "message": "Book with ID 999 not found",
  "uri": "https://library-api.example.com/errors/resource-not-found",
  "timestamp": 1704067200000
}
```

### Error Response Fields
| Field | Type | Description |
|-------|------|-------------|
| status | Integer | HTTP status code |
| message | String | Human-readable error message |
| uri | String | URI to error documentation |
| timestamp | Long | Unix timestamp when error occurred |

---

## Error Types and URIs

### 1. Resource Not Found (404)
**URI:** `https://library-api.example.com/errors/resource-not-found`

**Occurs when:**
- Requesting a book that doesn't exist
- Updating a non-existent book
- Deleting a non-existent book

**Example Response:**
```json
{
  "status": 404,
  "message": "Book with ID 999 not found",
  "uri": "https://library-api.example.com/errors/resource-not-found",
  "timestamp": 1704067200000
}
```

**Example Request:**
```bash
curl -X GET http://localhost:8080/api/v1/books/999
```

---

### 2. Invalid Argument (400)
**URI:** `https://library-api.example.com/errors/invalid-argument`

**Occurs when:**
- Creating a book without a title
- Providing invalid data in request body
- Missing required fields

**Example Response:**
```json
{
  "status": 400,
  "message": "Book title cannot be empty",
  "uri": "https://library-api.example.com/errors/invalid-argument",
  "timestamp": 1704067200000
}
```

**Example Request:**
```bash
curl -X POST http://localhost:8080/api/v1/books \
  -H "Content-Type: application/json" \
  -d '{"author": "John Doe"}'
```

---

### 3. Endpoint Not Found (404)
**URI:** `https://library-api.example.com/errors/endpoint-not-found`

**Occurs when:**
- Accessing a non-existent API endpoint
- Using wrong HTTP method

**Example Response:**
```json
{
  "status": 404,
  "message": "Endpoint not found: http://localhost:8080/api/v1/invalid",
  "uri": "https://library-api.example.com/errors/endpoint-not-found",
  "timestamp": 1704067200000
}
```

**Example Request:**
```bash
curl -X GET http://localhost:8080/api/v1/invalid
```

---

### 4. Internal Server Error (500)
**URI:** `https://library-api.example.com/errors/internal-server-error`

**Occurs when:**
- Unexpected server-side errors
- Database connection issues
- Unhandled exceptions

**Example Response:**
```json
{
  "status": 500,
  "message": "An unexpected error occurred",
  "uri": "https://library-api.example.com/errors/internal-server-error",
  "timestamp": 1704067200000
}
```

---

## HTTP Status Codes Reference

| Status Code | Meaning | Use Case |
|------------|---------|----------|
| 200 | OK | Successful GET, PUT request |
| 201 | Created | Successful POST request |
| 204 | No Content | Successful DELETE request |
| 400 | Bad Request | Invalid input data |
| 404 | Not Found | Resource or endpoint not found |
| 500 | Internal Server Error | Unexpected server error |

---

## Configuration Files

### application.yml
Located at: `src/main/resources/application.yml`

Key configurations:
- `server.port: 8080` - Application port
- `spring.mvc.throw-exception-if-no-handler-found: true` - Enable 404 handling
- `spring.web.resources.add-mappings: false` - Disable static resource serving
- `logging.level.com.library: DEBUG` - Enable debug logging

### OpenAPI Configuration
Located at: `src/main/java/com/library/config/OpenAPIConfig.java`

Provides:
- API documentation
- Server configuration
- Contact information
- License information

---

## Error Handling Flow

```
┌─────────────────────┐
│   Client Request    │
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│   Controller Layer  │
└──────────┬──────────┘
           │
      ┌────┴────┐
      │          │
      ▼          ▼
  Success    Exception
      │          │
      │          ▼
      │   ┌──────────────────┐
      │   │Exception Handler │
      │   └────────┬─────────┘
      │            │
      │            ▼
      │   ┌──────────────────┐
      │   │ ErrorResponse    │
      │   │ with URI         │
      │   └────────┬─────────┘
      │            │
      └────┬───────┘
           │
           ▼
┌─────────────────────┐
│  JSON Response      │
└─────────────────────┘
```

---

## Testing Error Scenarios

### Test 404 - Book Not Found
```bash
curl -X GET http://localhost:8080/api/v1/books/999 -v
```

### Test 400 - Invalid Input
```bash
curl -X POST http://localhost:8080/api/v1/books \
  -H "Content-Type: application/json" \
  -d '{}' -v
```

### Test 404 - Invalid Endpoint
```bash
curl -X GET http://localhost:8080/api/v1/invalid -v
```

### Test 204 - Successful Delete
```bash
curl -X DELETE http://localhost:8080/api/v1/books/1 -v
```

---

## Debugging Tips

1. **Enable Debug Logging:** Check `DEBUG` level logs in `application.yml`
2. **Check Swagger UI:** Visit `http://localhost:8080/swagger-ui.html`
3. **Review Error URIs:** Error URIs help identify issue categories
4. **Check Timestamps:** Use timestamps to correlate errors with logs
5. **Validate JSON:** Ensure request bodies are valid JSON

