# TouristManagementApi

A Spring Boot REST API for managing tourist records.

## Project Overview

This project provides CRUD operations for a `Tourist` entity through a REST controller.
It includes endpoints to create, read, update, patch, and delete tourist information.

## Technologies

- Java 17
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA
- MySQL Connector/J
- Maven

## Prerequisites

- Java 17 or later
- Maven
- MySQL running on `localhost:3306`

## Database Configuration

The project uses the following database configuration from `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/spring
spring.datasource.username=root
spring.datasource.password=Abhi@123
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Update the values as needed for your local MySQL setup.

## Build and Run

From the project root directory (`TouristManagementApi/TouristManagementApi`):

```bash
./mvnw clean package
./mvnw spring-boot:run
```

Or with Maven installed:

```bash
mvn clean package
mvn spring-boot:run
```

## Base URL

`http://localhost:8080/TouristManagementApi`

## API Endpoints

- `POST /TouristManagementApi/regTourist`
  - Create a new tourist record.
  - Request body: JSON representation of `Tourist`.

- `GET /TouristManagementApi/regTourist/{id}`
  - Retrieve a tourist by ID.

- `GET /TouristManagementApi/regalltourist`
  - Retrieve all tourists.

- `PUT /TouristManagementApi/updatetourist`
  - Update a tourist record.
  - Request body: JSON representation of `Tourist`.

- `PATCH /TouristManagementApi/updatetouristbudget/{id}/{budget}`
  - Update the budget for a specific tourist.

- `DELETE /TouristManagementApi/deletData/{id}`
  - Delete a tourist by ID.

## Notes

- The application uses Spring Data JPA and will update the schema automatically with `spring.jpa.hibernate.ddl-auto=update`.
- Review and adjust the MySQL credentials before running in your local environment.

## Helpful Links

- [Spring Boot Reference Guide](https://docs.spring.io/spring-boot/docs/4.1.0/reference/html/)
- [Spring Data JPA](https://docs.spring.io/spring-boot/docs/4.1.0/reference/html/data.html)
- [Spring Web](https://docs.spring.io/spring-boot/docs/4.1.0/reference/html/web.html)
