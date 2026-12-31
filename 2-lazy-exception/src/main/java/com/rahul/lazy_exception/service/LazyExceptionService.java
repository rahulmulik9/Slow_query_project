package com.rahul.lazy_exception.service;

import org.springframework.stereotype.Service;

import com.rahul.lazy_exception.dto.LazyExceptionResponse;
import com.rahul.lazy_exception.entity.Department;
import com.rahul.lazy_exception.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LazyExceptionService {

    private final DepartmentRepository departmentRepository;

    // ===== PROBLEM =====

    /**
     * Scenario: show one department with its number of employees.
     * What will happen: findById opens a session, loads the department and
     * closes the session. Then getEmployees().size() needs a session.
     * Result: LazyInitializationException.
     */
    // No @Transactional here, this is the mistake
    public LazyExceptionResponse createLazyExceptionProblem() {
        // The session is already closed after this line
        Department department = departmentRepository.findById(1L).orElseThrow();

        // Error here: the employees were never loaded
        int employees = department.getEmployees().size();

        return new LazyExceptionResponse(department.getName(), employees);
    }
}