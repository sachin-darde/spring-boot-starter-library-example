# Library Management System API

A comprehensive REST API for managing a digital library system built with Spring Boot, featuring user authentication, role-based access control, and book management capabilities.

## 🚀 Technology Stack

- **Java 17**
- **Spring Boot 3.5.6**
- **Spring Security** - Authentication & Authorization
- **Spring Data JPA** - Database operations
- **MySQL** - Database
- **JWT (JSON Web Tokens)** - Stateless authentication
- **Lombok** - Boilerplate code reduction
- **Maven** - Dependency management

## 📋 Prerequisites

Before running this application, make sure you have the following installed:

- **Java 17** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- **Git**

## 🛠️ Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd library
```

### 2. Database Setup

1. Create a MySQL database named `library`
2. Update the database configuration in `src/main/resources/application.properties`:

```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/library?createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Alternative: Using Maven Wrapper

```bash
# On Unix/Linux/macOS
./mvnw spring-boot:run

# On Windows
mvnw.cmd spring-boot:run
```

## 🔐 Authentication

The API uses JWT-based authentication with role-based access control. There are two user roles:

- **USER**: Can view books
- **ADMIN**: Can view and create books

### Getting Started with Authentication

1. **Register a new user** (creates USER role by default)
2. **Login** to get a JWT token
3. **Include the token** in subsequent requests using the `Authorization` header

## 📚 API Endpoints

### Authentication Endpoints

#### Register User
```http
POST /api/v1/auth/register
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "password": "password123",
  "phone": "+1234567890"
}
```

**Response:**
```json
{
  "message": "User registered successfully",
  "user": {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "role": "USER",
    "phone": "+1234567890",
    "createdAt": "2024-01-01T10:00:00",
    "updatedAt": "2024-01-01T10:00:00"
  }
}
```

#### Login User
```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "email": "john.doe@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "role": "USER"
  }
}
```

### Book Management Endpoints

#### Get All Books
```http
GET /api/v1/books
Authorization: Bearer <your-jwt-token>
```

**Response:**
```json
{
  "message": "Books fetched successfully",
  "books": [
    {
      "id": 1,
      "title": "Spring Boot in Action",
      "author": "Craig Walls",
      "description": "A comprehensive guide to Spring Boot",
      "image": "https://example.com/book1.jpg",
      "price": 49.99,
      "createdAt": "2024-01-01T10:00:00",
      "updatedAt": "2024-01-01T10:00:00"
    }
  ]
}
```

#### Get Book by ID
```http
GET /api/v1/books/{id}
Authorization: Bearer <your-jwt-token>
```

**Response:**
```json
{
  "message": "Book fetched successfully",
  "book": {
    "id": 1,
    "title": "Spring Boot in Action",
    "author": "Craig Walls",
    "description": "A comprehensive guide to Spring Boot",
    "image": "https://example.com/book1.jpg",
    "price": 49.99,
    "createdAt": "2024-01-01T10:00:00",
    "updatedAt": "2024-01-01T10:00:00"
  }
}
```

#### Create Book (Admin Only)
```http
POST /api/v1/books
Authorization: Bearer <admin-jwt-token>
Content-Type: application/json

{
  "title": "Java: The Complete Reference",
  "author": "Herbert Schildt",
  "description": "Comprehensive Java programming guide",
  "image": "https://example.com/java-book.jpg",
  "price": 59.99
}
```

**Response:**
```json
{
  "message": "Book created successfully",
  "book": {
    "id": 2,
    "title": "Java: The Complete Reference",
    "author": "Herbert Schildt",
    "description": "Comprehensive Java programming guide",
    "image": "https://example.com/java-book.jpg",
    "price": 59.99,
    "createdAt": "2024-01-01T11:00:00",
    "updatedAt": "2024-01-01T11:00:00"
  }
}
```

### Health Check Endpoint

#### Hello World
```http
GET /api/v1/hello
```

**Response:**
```
Hello World
```

## 🔒 Security Features

- **JWT Authentication**: Stateless token-based authentication
- **Role-based Access Control**: Different permissions for USER and ADMIN roles
- **Password Encryption**: BCrypt password hashing
- **CORS Configuration**: Configured for frontend integration
- **Input Validation**: Request validation using Bean Validation

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/dreamkasper/library/
│   │   ├── config/          # Security and application configuration
│   │   ├── controller/      # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entity/         # JPA entities
│   │   ├── exception/      # Exception handling
│   │   ├── repository/     # Data access layer
│   │   ├── security/       # JWT authentication filter
│   │   ├── service/        # Business logic layer
│   │   └── util/           # Utility classes
│   └── resources/
│       └── application.properties
└── test/                   # Test files
```

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

## 🚀 Deployment

### Production Configuration

1. Update `application.properties` with production database credentials
2. Set secure JWT secret key
3. Configure CORS for your frontend domain
4. Build the application:

```bash
mvn clean package
```

5. Run the JAR file:

```bash
java -jar target/library-0.0.1-SNAPSHOT.jar
```

## 📝 API Documentation

### Error Responses

The API returns standardized error responses:

```json
{
  "message": "Error description",
  "timestamp": "2024-01-01T10:00:00",
  "status": 400
}
```

### Common HTTP Status Codes

- `200 OK` - Request successful
- `201 Created` - Resource created successfully
- `400 Bad Request` - Invalid request data
- `401 Unauthorized` - Authentication required
- `403 Forbidden` - Insufficient permissions
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

If you encounter any issues or have questions, please:

1. Check the existing issues in the repository
2. Create a new issue with detailed information
3. Contact the development team

## 🔄 Version History

- **v0.0.1** - Initial release with basic authentication and book management

---

**Happy Coding! 🎉**
