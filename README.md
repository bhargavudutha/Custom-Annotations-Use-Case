# Department & Employee REST API with Validation and Custom Annotations

## Overview

This project is a Spring Boot REST API application that manages Department and Employee entities. The application includes CRUD operations, global exception handling, built-in validation annotations, and custom validation annotations.

---

## Task 1: Create Department Entity

Create a Department entity with the following fields:

* id
* title
* isActive
* createdAt

---

## Task 2: Create REST Endpoints for Department

Create the following REST APIs for Department:

| Method | Endpoint          | Description          |
| ------ | ----------------- | -------------------- |
| GET    | /departments      | Get all departments  |
| GET    | /departments/{id} | Get department by id |
| POST   | /departments      | Create department    |
| PUT    | /departments      | Update department    |
| DELETE | /departments      | Delete department    |

---

## Task 3: Write Exception Handling Logic

Implement global exception handling using `@RestControllerAdvice`.

Handle the following exceptions:

* DepartmentNotFoundException
* MethodArgumentNotValidException
* Generic Exception

The exception handler should return:

* Proper HTTP status codes
* Error message
* Timestamp
* Path

---

## Task 4: Add Fields to Department and Employee Entities for Validations

Add appropriate fields in Department and Employee entities so that the following validations can be applied:

### Required Validation Annotations

* @Null
* @NotNull
* @AssertTrue
* @AssertFalse
* @Min
* @Max
* @DecimalMin
* @DecimalMax
* @Negative
* @NegativeOrZero
* @Positive
* @PositiveOrZero
* @Size
* @Digits
* @Past
* @PastOrPresent
* @Future
* @FutureOrPresent
* @Pattern
* @Email
* @CreditCardNumber
* @URL
* @NotEmpty
* @NotBlank
* @Length
* @Range

These validations should be implemented using DTO classes.

---

## Task 5: Create Custom Annotation – Prime Number

Create a custom annotation to validate that a number is a prime number.

### Annotation Name:

PrimeNumber

### Example Usage:

```java
@PrimeNumber(message = "Number must be prime")
private Integer primeReferenceNumber;
```

---

## Task 6: Create Custom Annotation – Password Validation

Create a custom annotation to validate a password field with the following rules:

* Must contain at least one uppercase letter
* Must contain at least one lowercase letter
* Must contain at least one special character
* Minimum length must be 10 characters

### Annotation Name:

ValidPassword

### Example Usage:

```java
@ValidPassword
private String departmentPassword;
```

---

## Task 7: Use DTO for Validation

Use Request DTO classes and apply all validations on DTO instead of Entity.

Example DTOs:

* DepartmentRequestDto
* EmployeeRequestDto

Use `@Valid` in Controller to validate request body.

---

## Task 8: Test All APIs

Test all APIs using Postman or Swagger.

Verify the following:

* Valid request returns success response
* Invalid request returns validation errors
* Exception handling returns proper error response

---

## Task 9: Project Structure

Follow layered architecture:

```
controller → service → repository → entity → dto → exception → annotations → validator
```

Suggested package structure:

```
com.task.customannotations
│
├── annotations
├── controllers
├── dtos
├── entities
├── exceptions
├── repositories
├── services
└── validators
```

---

## Task 10: Expected Outcome

At the end of this assignment, the project should:

* Expose Department REST APIs
* Perform field validations using standard validation annotations
* Implement custom validation annotations
* Handle exceptions globally
* Return proper HTTP responses
* Follow layered architecture
* Use DTO for request validation

---

## Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Jakarta Validation
* Hibernate Validator
* Lombok
* Maven
* MySQL / H2 Database

---

## Conclusion

This project demonstrates how to build REST APIs using Spring Boot with proper validation, custom annotations, exception handling, and layered architecture.
