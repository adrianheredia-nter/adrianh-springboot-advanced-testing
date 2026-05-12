# Spring Boot Advanced Testing - Block 8 Exam

## Description

This project is a Spring Boot application that manages users and their addresses. It demonstrates testing practices with JUnit 5, including unit tests with Mockito and integration tests with an H2 in-memory database.

## Technologies

- **Java**: 17
- **Spring Boot**: 3.2.5
- **Spring Data JPA**: For persistence operations
- **H2 Database**: In-memory database for testing (create-drop mode)
- **JUnit 5**: Testing framework
- **Mockito**: Mocking framework for unit tests
- **JaCoCo**: Code coverage reporting

## Project Structure

```
src/
├── main/
│   ├── java/com/nter/evaluanter/
│   │   ├── entity/
│   │   │   ├── UserEntity.java
│   │   │   └── Address.java
│   │   ├── exception/
│   │   │   ├── UserNotFoundException.java
│   │   │   └── UserAlreadyExistsException.java
│   │   ├── repository/
│   │   │   ├── UserEntityRepository.java
│   │   │   └── AddressRepository.java
│   │   ├── service/
│   │   │   ├── UserEntityService.java
│   │   │   ├── AddressService.java
│   │   │   └── impl/
│   │   │       ├── UserEntityServiceImpl.java
│   │   │       └── AddressServiceImpl.java
│   │   └── ExamenBloque8Application.java
│   └── resources/
│       └── application.properties
└── test/
    ├── java/com/nter/evaluanter/
    │   ├── UserEntityServiceImplTest.java
    │   ├── AddressServiceImplTest.java
    │   ├── entity/
    │   │   ├── UserEntityTest.java
    │   │   └── AddressTest.java
    │   ├── exception/
    │   │   ├── UserNotFoundExceptionTest.java
    │   │   └── UserAlreadyExistsExceptionTest.java
    │   └── integration/
    │       ├── UserEntityServiceIntegrationTest.java
    │       └── AddressServiceIntegrationTest.java
    └── resources/
        └── application-test.properties
```

## Setup and Execution

### Prerequisites

- JDK 17 or higher
- Maven 3.8+

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

### Run Tests

```bash
mvn test
```

### Generate Coverage Report

```bash
mvn test jacoco:report
```

The coverage report will be generated at `target/site/jacoco/index.html`.

### Run Tests by Tag

```bash
# Run only unit tests
mvn test -Dgroups="unit"

# Run only integration tests
mvn test -Dgroups="integration"

# Run only service tests
mvn test -Dgroups="service"
```

## Testing Strategy

### Unit Tests (Mockito)

- **UserEntityServiceImplTest**: Tests all CRUD operations for user service, including:
  - Creating users (success and duplicate email scenarios)
  - Finding users by ID and email (success and not-found scenarios)
  - Finding all users (with data and empty list)
  - Deleting users (success and not-found scenarios)

- **AddressServiceImplTest**: Tests all CRUD operations for address service, including:
  - Creating addresses
  - Finding addresses by ID (success and not-found scenarios)
  - Finding all addresses (with data and empty list)
  - Updating addresses (success and not-found scenarios)
  - Deleting addresses (success and not-found scenarios)

### Entity Tests

- **UserEntityTest**: Tests constructors, getters, setters, and toString
- **AddressTest**: Tests constructors, getters, setters, and toString

### Exception Tests

- **UserNotFoundExceptionTest**: Tests both constructors and inheritance
- **UserAlreadyExistsExceptionTest**: Tests both constructors and inheritance

### Integration Tests

- **UserEntityServiceIntegrationTest**: End-to-end tests using H2 database with create-drop
- **AddressServiceIntegrationTest**: End-to-end tests using H2 database with create-drop

## Test Database Configuration

Tests use a separate H2 in-memory database configured in `src/test/resources/application-test.properties` with `spring.jpa.hibernate.ddl-auto=create-drop`. This ensures:
- Tests do not affect the main database
- Database schema is created fresh for each test run
- All data is cleaned up after tests complete

## JUnit 5 Tags Used

1. `@Tag("unit")` - Unit tests
2. `@Tag("integration")` - Integration tests
3. `@Tag("service")` - Service layer tests
4. `@Tag("entity")` - Entity tests
5. `@Tag("exception")` - Exception tests
6. `@Tag("create")` - Create operation tests
7. `@Tag("find")` - Find operation tests
8. `@Tag("update")` - Update operation tests
9. `@Tag("delete")` - Delete operation tests

## Code Coverage

The project achieves **100% method coverage** on all classes except `ExamenBloque8Application.java`, as specified in the exam requirements.

## Author

Adrian Heredia
