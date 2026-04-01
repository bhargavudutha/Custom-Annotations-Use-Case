package com.task.customannotations.dtos;

import com.task.customannotations.annotations.PrimeNumber;
import com.task.customannotations.annotations.ValidPassword;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class EmployeeRequestDto {

    @Null(message = "Id must be null while creating employee")
    private Long id;

    @NotBlank(message = "Employee name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 chars")
    private String name;

    @NotNull(message = "Email is required")
    @Email(message = "Invalid email")
    private String email;

    @ValidPassword
    private String password;

    @Positive(message = "Salary must be positive")
    @Digits(integer = 8, fraction = 2, message = "Invalid salary format")
    private BigDecimal salary;

    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 65, message = "Age must be at most 65")
    private Integer age;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @PastOrPresent(message = "Joining date cannot be in future")
    private LocalDate joiningDate;

    @Future(message = "Contract end date must be in the future")
    private LocalDate contractEndDate;

    @FutureOrPresent(message = "Next appraisal date must be present or future")
    private LocalDate nextAppraisalDate;

    @Pattern(regexp = "^[A-Z]{3}[0-9]{4}$", message = "Employee code format invalid")
    private String employeeCode;

    @Length(min = 10, max = 200, message = "Address length invalid")
    private String address;

    @Range(min = 1, max = 10, message = "Experience rating must be between 1 and 10")
    private Integer experienceRating;

    @PositiveOrZero(message = "Bonus must be zero or positive")
    private Integer bonus;

    @NegativeOrZero(message = "Tax adjustment must be negative or zero")
    private Integer taxAdjustment;

    @DecimalMin(value = "1.00", message = "Project allowance minimum is 1.00")
    @DecimalMax(value = "100000.00", message = "Project allowance too large")
    private BigDecimal projectAllowance;

    @NotEmpty(message = "Emergency contact cannot be empty")
    private String emergencyContact;

    @URL(message = "Profile URL invalid")
    private String profileUrl;

    @PrimeNumber(message = "Lucky prime number must be prime")
    private Integer luckyPrimeNumber;

    @NotNull(message = "Active flag required")
    @AssertTrue(message = "Employee must be active")
    private Boolean active;

    @NotNull(message = "Blacklisted flag required")
    @AssertFalse(message = "Employee should not be blacklisted")
    private Boolean blacklisted;

    @NotNull(message = "Created time required")
    private LocalDateTime createdAt;

    @NotNull(message = "Department id is required")
    private Long departmentId;
}
