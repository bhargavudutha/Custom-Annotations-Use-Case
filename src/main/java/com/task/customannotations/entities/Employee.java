package com.task.customannotations.entities;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private BigDecimal salary;
    private Integer age;
    private LocalDate dateOfBirth;
    private LocalDate joiningDate;
    private LocalDate contractEndDate;
    private LocalDate nextAppraisalDate;
    private String employeeCode;
    private String address;
    private Integer experienceRating;
    private Integer bonus;
    private Integer taxAdjustment;
    private BigDecimal projectAllowance;
    private String emergencyContact;
    private String profileUrl;
    private Integer luckyPrimeNumber;
    private Boolean active;
    private Boolean blacklisted;
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}