package com.task.customannotations.dtos;

import com.task.customannotations.annotations.PrimeNumber;
import com.task.customannotations.annotations.ValidPassword;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.CreditCardNumber;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class DepartmentRequestDto {

    @Null(message = "Id must be null while creating department")
    private Long id;

    @NotBlank(message = "Title cannot be blank")
    @Size(min = 3, max = 50, message = "Title must be between 3 and 50 characters")
    private String title;

    @NotNull(message = "isActive is required")
    @AssertTrue(message = "Department must be active")
    private Boolean isActive;

    @PastOrPresent(message = "createdAt must be past or present")
    private LocalDateTime createdAt;

    @NotNull(message = "Department code is required")
    @Pattern(regexp = "DEP-[0-9]{3}", message = "Department code must be like DEP-101")
    private String departmentCode;

    @Min(value = 1, message = "Minimum floor is 1")
    @Max(value = 20, message = "Maximum floor is 20")
    private Integer floorNumber;

    @DecimalMin(value = "1000.50", message = "Budget must be at least 1000.50")
    @DecimalMax(value = "9999999.99", message = "Budget exceeded allowed limit")
    @Digits(integer = 7, fraction = 2, message = "Invalid budget format")
    private BigDecimal budget;

    @Negative(message = "Previous loss must be negative")
    private Integer previousLoss;

    @NegativeOrZero(message = "Penalty amount must be negative or zero")
    private Integer penaltyAmount;

    @Positive(message = "Employee count must be positive")
    private Integer employeeCount;

    @PositiveOrZero(message = "Open positions must be zero or positive")
    private Integer openPositions;

    @Past(message = "Established date must be in the past")
    private LocalDate establishedDate;

    @Future(message = "Next audit date must be in the future")
    private LocalDate nextAuditDate;

    @FutureOrPresent(message = "Review date must be future or present")
    private LocalDate reviewDate;

    @Email(message = "Invalid email format")
    private String contactEmail;

    @CreditCardNumber(message = "Invalid corporate card number")
    private String corporateCardNumber;

    @URL(message = "Invalid website URL")
    private String websiteUrl;

    @NotEmpty(message = "Tags cannot be empty")
    private String tags;

    @Length(min = 5, max = 100, message = "Description must be between 5 and 100 chars")
    private String description;

    @Range(min = 1, max = 5, message = "Rating must be between 1 and 5")
    private Integer rating;

    @PrimeNumber(message = "Prime reference number must be prime")
    private Integer primeReferenceNumber;

    @ValidPassword
    private String departmentPassword;

    @NotNull(message = "Archived flag is required")
    @AssertFalse(message = "Archived must be false")
    private Boolean archived;
}
