package com.rahul.too_much_data.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.rahul.too_much_data.dto.TwoListsResponse;
import com.rahul.too_much_data.entity.Department;
import com.rahul.too_much_data.repository.DepartmentRepository;
import com.rahul.too_much_data.util.QueryCounter;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TwoListsService {

    private static final Long DEPARTMENT_ID = 1L;

    private final DepartmentRepository departmentRepository;
    private final QueryCounter queryCounter;
    private final JdbcTemplate jdbcTemplate;

    // ===== PROBLEM =====

    /**
     * Scenario: show one department with its employees and its projects.
     * What will happen: both lists are joined in one query, so every employee
     * is repeated for every project.
     * Result: 100 employees x 10 projects = 1,000 rows.
     */
    public TwoListsResponse createTwoListsProblem() {
        queryCounter.start();
        Department department = departmentRepository.findWithBothLists(DEPARTMENT_ID).orElseThrow();
        long queries = queryCounter.getQueries();
        long timeMs = queryCounter.getTimeMs();

        // Count the rows that the same join returns
        long rows = jdbcTemplate.queryForObject("""
                SELECT count(*)
                FROM department d
                LEFT JOIN employee e ON e.department_id = d.id
                LEFT JOIN project p ON p.department_id = d.id
                WHERE d.id = 1
                """, Long.class);

        return new TwoListsResponse(department.getName(), department.getEmployees().size(),
                department.getProjects().size(), queries, rows, timeMs);
    }

    // ===== FIX =====

    /**
     * Scenario: the same page, one department with its employees and projects.
     * Fix: load each list in its own query.
     * What will happen: the rows are added, not multiplied.
     * Result: 100 + 10 = 110 rows.
     */
    @Transactional(readOnly = true)
    public TwoListsResponse fixTwoListsWithSeparateQueries() {
        queryCounter.start();

        // 100 rows
        Department department = departmentRepository.findWithEmployees(DEPARTMENT_ID).orElseThrow();

        // 10 rows, Hibernate fills the projects of the same department object
        departmentRepository.findWithProjects(DEPARTMENT_ID);

        int employees = department.getEmployees().size();
        int projects = department.getProjects().size();

        // Each query returns one row for each item in its list
        long rows = employees + projects;

        return new TwoListsResponse(department.getName(), employees, projects,
                queryCounter.getQueries(), rows, queryCounter.getTimeMs());
    }




}