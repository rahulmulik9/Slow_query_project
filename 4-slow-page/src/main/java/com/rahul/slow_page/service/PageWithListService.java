package com.rahul.too_much_data.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.rahul.too_much_data.dto.PageWithListResponse;
import com.rahul.too_much_data.entity.Department;
import com.rahul.too_much_data.repository.DepartmentRepository;
import com.rahul.too_much_data.util.QueryCounter;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PageWithListService {

    private static final int PAGE_SIZE = 10;

    private final DepartmentRepository departmentRepository;
    private final QueryCounter queryCounter;

    // ===== PROBLEM =====

    /**
     * Scenario: show the first 10 departments with their employees.
     * What will happen: the SQL has no limit, so everything is loaded
     * and Java keeps only 10 departments.
     * Result: about 1,01,000 entities loaded to show 10 departments.
     */
    public PageWithListResponse createPageWithListProblem() {
        queryCounter.start();
        List<Department> list = departmentRepository.findPageInMemory(PageRequest.of(0, PAGE_SIZE));
        return createResponse(list);
    }

    // Used by the problem and the fix
    private PageWithListResponse createResponse(List<Department> list) {
        int employees = 0;
        for (Department department : list) {
            employees += department.getEmployees().size();
        }
        return new PageWithListResponse(list.size(), employees, queryCounter.getQueries(),
                queryCounter.getLoadedEntities(), queryCounter.getTimeMs());
    }


    // ===== FIX =====

    /**
     * Scenario: the same page, the first 10 departments with their employees.
     * Fix: first load the 10 ids, then load only those departments.
     * What will happen: LIMIT runs in the database, on departments only.
     * Result: 2 queries, 1,010 entities loaded.
     */
    public PageWithListResponse fixPageWithListWithTwoQueries() {
        queryCounter.start();

        // 1 query, only 10 ids
        List<Long> ids = departmentRepository.findPageIds(PageRequest.of(0, PAGE_SIZE));

        // 1 query, only these 10 departments and their employees
        List<Department> list = departmentRepository.findWithEmployeesByIds(ids);

        return createResponse(list);
    }
}