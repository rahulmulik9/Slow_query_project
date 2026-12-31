package com.rahul.too_much_data.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.rahul.too_much_data.dto.SlowPageResponse;
import com.rahul.too_much_data.entity.Employee;
import com.rahul.too_much_data.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SlowPageService {

    private static final int PAGE_SIZE = 20;

    private final EmployeeRepository employeeRepository;
    private final JdbcTemplate jdbcTemplate;

    // ===== PROBLEM =====

    /**
     * Scenario: open a very late page of the employee list.
     * What will happen: OFFSET makes PostgreSQL read all the earlier rows
     * and throw them away.
     * Result: 1,00,000 rows read to show 20.
     */
    public SlowPageResponse createSlowPageProblem(int page) {
        long start = System.nanoTime();
        List<Employee> employees =
                employeeRepository.findAllByOrderByIdAsc(PageRequest.of(page, PAGE_SIZE));
        double timeMs = (System.nanoTime() - start) / 1_000_000.0;

        // Ask PostgreSQL how it runs this page
        int offset = page * PAGE_SIZE;
        List<String> plan = jdbcTemplate.queryForList(
                "EXPLAIN ANALYZE SELECT * FROM employee ORDER BY id LIMIT " + PAGE_SIZE
                        + " OFFSET " + offset,
                String.class);

        return createResponse(employees, timeMs, plan);
    }

    // Used by the problem and the fix
    private SlowPageResponse createResponse(List<Employee> employees, double timeMs, List<String> plan) {
        long firstId = employees.get(0).getId();
        long lastId = employees.get(employees.size() - 1).getId();
        return new SlowPageResponse(firstId, lastId, timeMs, plan);
    }


    // ===== FIX =====

    /**
     * Scenario: the same late page of the employee list.
     * Fix: send the last id of the previous page, not a page number.
     * What will happen: the index jumps to that id and reads the next 20 rows.
     * Result: 20 rows read to show 20, as fast as the first page.
     */
    public SlowPageResponse fixSlowPageWithKeyset(long lastId) {
        long start = System.nanoTime();
        List<Employee> employees = employeeRepository.findTop20ByIdGreaterThanOrderByIdAsc(lastId);
        double timeMs = (System.nanoTime() - start) / 1_000_000.0;

        // Ask PostgreSQL how it runs this page
        List<String> plan = jdbcTemplate.queryForList(
                "EXPLAIN ANALYZE SELECT * FROM employee WHERE id > " + lastId
                        + " ORDER BY id LIMIT " + PAGE_SIZE,
                String.class);

        return createResponse(employees, timeMs, plan);
    }
}