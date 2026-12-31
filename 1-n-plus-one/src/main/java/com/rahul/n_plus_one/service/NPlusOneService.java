package com.rahul.n_plus_one.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.n_plus_one.dto.NPlusOneResponse;
import com.rahul.n_plus_one.entity.Department;
import com.rahul.n_plus_one.repository.DepartmentRepository;
import com.rahul.n_plus_one.util.QueryCounter;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NPlusOneService {

    private final DepartmentRepository departmentRepository;
    private final QueryCounter queryCounter;

    // ===== PROBLEM =====

    /**
     * Scenario: show departments with the number of employees in each.
     * What will happen: 1 query loads the departments, then each
     * getEmployees().size() sends 1 more query.
     * Result: 100 departments need 101 queries.
     */
    @Transactional(readOnly = true)
    public NPlusOneResponse createNPlusOneProblem(long departments) {
        queryCounter.start();

        // 1 query
        List<Department> list = departmentRepository.findByIdLessThanEqual(departments);

        int employees = 0;
        for (Department department : list) {
            // 1 more query for each department
            employees += department.getEmployees().size();
        }

        return new NPlusOneResponse(list.size(), employees,
                queryCounter.getQueries(), queryCounter.getTimeMs());
    }
}