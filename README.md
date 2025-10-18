# Demiryol - Railway Cargo Control Platform Backend

A comprehensive web application backend for railway wagon and cargo control system built with Spring Boot.

## 📋 Overview

Demiryol is a railway cargo controlling platform that manages:
- Station handbooks and routing information
- Cargo type classifications and handling procedures
- Carriage rental management and tracking
- Route planning and optimization
- User authentication and authorization

## 🚀 Features

- **Station Management**: Complete station handbook with search and filtering capabilities
- **Cargo Control**: Cargo type management with Excel import functionality
- **Carriage Tracking**: Railway carriage rental and type management
- **Route Planning**: Route handbook for efficient cargo transportation
- **Security**: JWT-based authentication with role-based access control
- **API Documentation**: Swagger/OpenAPI integration for comprehensive API docs
- **Data Import**: Excel file processing for bulk data operations

## 🛠 Technology Stack

- **Framework**: Spring Boot 2.3.5
- **Language**: Java 11
- **Database**: PostgreSQL
- **Security**: Spring Security with JWT
- **Documentation**: Swagger/OpenAPI 3
- **Build Tool**: Maven
- **Database Migration**: Flyway
- **File Processing**: Apache POI for Excel operations

## 📦 Dependencies

### Core Dependencies
- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Security
- PostgreSQL Driver
- Flyway Core

### Additional Libraries
- JWT (JSON Web Tokens) - `io.jsonwebtoken:jjwt:0.9.1`
- ModelMapper - `org.modelmapper:modelmapper:2.3.2`
- Apache POI - `org.apache.poi:poi-ooxml:4.1.0`
- SpringDoc OpenAPI - `org.springdoc:springdoc-openapi-ui:1.5.0`

## 🏗 Project Structure

```
src/main/java/com/turkmentranzit/demiryol/
├── config/          # Configuration classes
├── data/            # Entity classes and repositories
├── security/        # Security configuration and filters
├── service/         # Business logic layer
├── shared/          # DTOs and shared models
├── ui/              # Controllers and response models
└── util/            # Utility classes
```

## ⚙️ Configuration

### Database Configuration
```properties
spring.datasource.url=jdbc:postgresql://192.168.1.103/railway_db
spring.datasource.username=railway
spring.datasource.password=railway
```

### JWT Configuration
```properties
authorization.token.header.name=Authorization
authorization.token.header.prefix=Bearer
token.expiration_time=864000000
token.secret=dfsdlFVEVD67ujyhgf@wDXCV667uhnbvfcdsw
```

### File Upload Configuration
```properties
spring.servlet.multipart.max-file-size=50MB
spring.servlet.multipart.max-request-size=50MB
upload.path=/path/to/uploads
```

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- PostgreSQL database
- Maven 3.6+

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd demiryol
   ```

2. **Configure database**
   - Create PostgreSQL database named `railway_db`
   - Update database credentials in `application.properties`

3. **Build the project**
   ```bash
   ./mvnw clean install
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:9000`

## 📚 API Documentation

Once the application is running, access the Swagger UI at:
```
http://localhost:9000/swagger-ui.html
```

## 🔐 Authentication

The API uses JWT-based authentication. To access protected endpoints:

1. **Login** via `/api/auth/login` with valid credentials
2. **Include JWT token** in subsequent requests:
   ```
   Authorization: Bearer <your-jwt-token>
   ```

## 📊 Main API Endpoints

### Authentication
- `POST /api/auth/login` - User authentication

### Station Management
- `GET /api/station-handbook` - Get all stations with pagination and search
- `GET /api/station-handbook/populate/{code}` - Import stations from Excel

### Cargo Management
- `GET /api/cargo-handbook` - Get cargo types with pagination and search
- `GET /api/cargo-handbook/populate/{code}` - Import cargo data from Excel

### Carriage Management
- `GET /api/carriage-rent` - Get carriage rental information
- `GET /api/carriage-type` - Get carriage types

### Route Management
- `GET /api/route-handbook` - Get route information

## 📁 File Upload Support

The system supports Excel file imports for:
- Station data (`V_STAN.xlsx`)
- Cargo data (`V_GRUZ.xlsx`)
- Route data (`V_DOR.xlsx`)
- Carriage data (`ARVAG_TRK.xlsx`)

Files should be placed in the configured upload directory.

## 🔒 Security Features

- Role-based access control (ADMIN role required for most operations)
- JWT token authentication
- Password encryption
- CORS configuration
- Request size limitations

## 🗄️ Database Schema

The application uses Flyway for database migrations. Migration scripts are located in `src/main/resources/db/migration/`.

## 📝 Logging

Application logs are written to `railway.log` file with configurable log levels.

## 🧪 Testing

Run tests using:
```bash
./mvnw test
```

## 🚀 Deployment

### Production Configuration

1. **Update application.properties** for production environment
2. **Set environment variables**:
   ```bash
   export SPRING_DATASOURCE_URL=jdbc:postgresql://prod-host/railway_db
   export SPRING_DATASOURCE_USERNAME=prod_user
   export SPRING_DATASOURCE_PASSWORD=prod_password
   ```

3. **Build production JAR**:
   ```bash
   ./mvnw clean package -Pprod
   ```

4. **Run the application**:
   ```bash
   java -jar target/demiryol-0.0.1-SNAPSHOT.jar
   ```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the Apache License 2.0.

## 📞 Support

For support and questions, please contact the development team.

---

**Note**: This is a backend API service. Ensure you have the corresponding frontend application to interact with the system through a user interface.