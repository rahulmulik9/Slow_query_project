package com.rahul.lazy_exception.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.lazy_exception.dto.NPlusOneResponse;
import com.rahul.lazy_exception.entity.Department;
import com.rahul.lazy_exception.repository.DepartmentRepository;
import com.rahul.lazy_exception.util.QueryCounter;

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


    // ===== FIX =====

    /**
     * Scenario: the same page, departments with the number of employees.
     * Fix: @EntityGraph loads the employees together with the departments.
     * What will happen: 1 query with a LEFT JOIN, and the loop sends no query.
     * Result: 100 departments need only 1 query.
     */
    @Transactional(readOnly = true)
    public NPlusOneResponse fixNPlusOneWithEntityGraph(long departments) {
        queryCounter.start();

        // 1 query, employees are already inside
        List<Department> list = departmentRepository.findWithEmployeesByIdLessThanEqual(departments);

        int employees = 0;
        for (Department department : list) {
            // No query here
            employees += department.getEmployees().size();
        }

        return new NPlusOneResponse(list.size(), employees,
                queryCounter.getQueries(), queryCounter.getTimeMs());
    }




    /**
     * Scenario: the same page, departments with the number of employees.
     * Fix: JOIN FETCH in our own query loads the employees too.
     * What will happen: 1 query with a LEFT JOIN, and the loop sends no query.
     * Result: 100 departments need only 1 query.
     */
    @Transactional(readOnly = true)
    public NPlusOneResponse fixNPlusOneWithJoinFetch(long departments) {
        queryCounter.start();

        // 1 query, employees are already inside
        List<Department> list = departmentRepository.findWithJoinFetch(departments);

        int employees = 0;
        for (Department department : list) {
            // No query here
            employees += department.getEmployees().size();
        }

        return new NPlusOneResponse(list.size(), employees,
                queryCounter.getQueries(), queryCounter.getTimeMs());
    }
}