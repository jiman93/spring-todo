# Spring Todo API

A RESTful API for managing todo items built with Spring Boot.

## Features

- Create, read, update, and delete todo items
- RESTful API endpoints
- In-memory H2 database for development
- Spring Data JPA for data persistence
- Spring Boot auto-configuration

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

### Database Console

You can access the H2 database console at `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

## API Endpoints

*Todo API endpoints will be documented here once implemented*

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/springtodo/
│   │       └── SpringTodoApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── com/example/springtodo/
```

## Technologies Used

- Spring Boot 3.2.0
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Java 17
