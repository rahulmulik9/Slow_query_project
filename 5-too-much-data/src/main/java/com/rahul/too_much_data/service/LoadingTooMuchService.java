package com.rahul.too_much_data.service;

import java.util.ArrayList;
import java.util.List;

import com.rahul.too_much_data.dto.EmployeeNameDto;
import org.springframework.stereotype.Service;

import com.rahul.too_much_data.dto.LoadingTooMuchResponse;
import com.rahul.too_much_data.entity.Employee;
import com.rahul.too_much_data.repository.EmployeeRepository;
import com.rahul.too_much_data.util.QueryCounter;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoadingTooMuchService {

    private final EmployeeRepository employeeRepository;
    private final QueryCounter queryCounter;

    // ===== PROBLEM =====

    /**
     * Scenario: show only the employee names in a dropdown.
     * What will happen: findAll loads every column and creates a full
     * Employee entity for each row.
     * Result: 1,00,000 entities loaded, but only the names are used.
     */
    public LoadingTooMuchResponse createLoadingTooMuchProblem() {
        queryCounter.start();

        // Loads id, name, email, salary and department_id
        List<Employee> employees = employeeRepository.findAll();

        List<String> names = new ArrayList<>();
        for (Employee employee : employees) {
            // Only the name is used
            names.add(employee.getName());
        }

        return new LoadingTooMuchResponse(names.size(), names.get(0), queryCounter.getQueries(),
                queryCounter.getLoadedEntities(), queryCounter.getTimeMs());
    }


    // ===== FIX =====

    /**
     * Scenario: the same dropdown, only the employee names.
     * Fix: a DTO projection selects only id and name.
     * What will happen: the SQL reads 2 columns and creates small records.
     * Result: 0 entities loaded, the same names.
     */
    public LoadingTooMuchResponse fixLoadingTooMuchWithDto() {
        queryCounter.start();

        // Loads only id and name
        List<EmployeeNameDto> employees = employeeRepository.findAllNames();

        List<String> names = new ArrayList<>();
        for (EmployeeNameDto employee : employees) {
            names.add(employee.name());
        }

        return new LoadingTooMuchResponse(names.size(), names.get(0), queryCounter.getQueries(),
                queryCounter.getLoadedEntities(), queryCounter.getTimeMs());
    }
}