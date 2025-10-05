
```markdown
# Accounts Service

A Spring Boot-based RESTful service for managing customer accounts.

## Features

- Create new customer accounts
- Fetch account details by mobile number
- Update account and customer information
- Custom exception handling for resource not found and duplicate customers

## Technologies

- Java
- Spring Boot
- Maven
- SQL (JPA/Hibernate)
- Lombok

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- A SQL database (e.g., MySQL, PostgreSQL)

### Build & Run

```bash
mvn clean install
mvn spring-boot:run
```

### API Endpoints

- `POST /accounts` - Create a new account
- `GET /accounts/{mobileNumber}` - Fetch account by mobile number
- `PUT /accounts` - Update account information

## Exception Handling

Custom exceptions:
- `CustomerAlreadyExistsException`
- `ResourceNotFoundException`

## Project Structure

- `controller` - REST controllers
- `service` - Business logic
- `repository` - Data access
- `entity` - JPA entities
- `dto` - Data transfer objects
- `exception` - Custom exceptions
- `mapper` - DTO/entity mappers

## License

MIT
```
