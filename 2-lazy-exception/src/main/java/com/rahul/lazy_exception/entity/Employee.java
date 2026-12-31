package com.rahul.lazy_exception.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employee",
        indexes = @Index(name = "idx_employee_department_id", columnList = "department_id"))
@Getter
@Setter
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // No unique rule: it would create an index and spoil Step 3
    private String email;

    private BigDecimal salary;

    // The default here is EAGER, so LAZY must be written
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
}