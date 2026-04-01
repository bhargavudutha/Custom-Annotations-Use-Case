package com.task.customannotations.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "departments")
@Getter
@Setter
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private Boolean isActive;
    private LocalDateTime createdAt;

    private String departmentCode;
    private Integer floorNumber;
    private BigDecimal budget;
    private Integer previousLoss;
    private Integer penaltyAmount;
    private Integer employeeCount;
    private Integer openPositions;
    private LocalDate establishedDate;
    private LocalDate nextAuditDate;
    private LocalDate reviewDate;
    private String contactEmail;
    private String corporateCardNumber;
    private String websiteUrl;
    private String tags;
    private String description;
    private Integer rating;
    private Integer primeReferenceNumber;
    private String departmentPassword;
    private Boolean archived;
}