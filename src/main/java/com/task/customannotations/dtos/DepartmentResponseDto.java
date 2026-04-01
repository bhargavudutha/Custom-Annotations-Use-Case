package com.task.customannotations.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class DepartmentResponseDto {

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
    private String websiteUrl;
    private String tags;
    private String description;
    private Integer rating;
    private Integer primeReferenceNumber;
    private Boolean archived;
}