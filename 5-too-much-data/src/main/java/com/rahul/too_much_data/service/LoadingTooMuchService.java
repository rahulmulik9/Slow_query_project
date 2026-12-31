package com.rahul.too_much_data.service;

import java.util.ArrayList;
import java.util.List;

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
}