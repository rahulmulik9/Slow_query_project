package com.rahul.too_much_data.service;

import org.springframework.stereotype.Service;

import com.rahul.too_much_data.dto.LazyExceptionResponse;
import com.rahul.too_much_data.entity.Department;
import com.rahul.too_much_data.repository.DepartmentRepository;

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



    // ===== FIX =====

    /**
     * Scenario: the same page, one department with its number of employees.
     * Fix: JOIN FETCH loads the employees together with the department.
     * What will happen: the session still closes, but the list is already loaded.
     * Result: no error, the employees are shown.
     */
    public LazyExceptionResponse fixLazyExceptionWithJoinFetch() {
        // The session is closed after this line, but the employees are already loaded
        Department department = departmentRepository.findWithEmployees(1L).orElseThrow();

        // No error here
        int employees = department.getEmployees().size();

        return new LazyExceptionResponse(department.getName(), employees);
    }
}