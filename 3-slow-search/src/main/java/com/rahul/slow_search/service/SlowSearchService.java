package com.rahul.too_much_data.service;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.rahul.too_much_data.dto.SlowSearchResponse;
import com.rahul.too_much_data.entity.Employee;
import com.rahul.too_much_data.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SlowSearchService {

    private static final String EMAIL = "employee99999@example.com";

    private final EmployeeRepository employeeRepository;
    private final JdbcTemplate jdbcTemplate;

    // ===== PROBLEM =====

    /**
     * Scenario: find one employee by email.
     * What will happen: email has no index, so PostgreSQL checks every row.
     * Result: Seq Scan, 1,00,000 rows read to find 1.
     */
    public SlowSearchResponse createSlowSearchProblem() {
        // Remove the index, so the problem comes every time
        jdbcTemplate.execute("DROP INDEX IF EXISTS idx_employee_email");

        return search();
    }

    // The same search is used by the problem and the fix
    private SlowSearchResponse search() {
        long start = System.nanoTime();
        Employee employee = employeeRepository.findByEmail(EMAIL).orElseThrow();
        double timeMs = (System.nanoTime() - start) / 1_000_000.0;

        // Ask PostgreSQL how it runs this search
        List<String> plan = jdbcTemplate.queryForList(
                "EXPLAIN ANALYZE SELECT * FROM employee WHERE email = '" + EMAIL + "'",
                String.class);

        return new SlowSearchResponse(employee.getName(), timeMs, plan);
    }


    // ===== FIX =====

    /**
     * Scenario: the same search, one employee by email.
     * Fix: an index on email.
     * What will happen: PostgreSQL finds the email in the index and goes
     * directly to that row.
     * Result: Index Scan, no rows thrown away.
     */
    public SlowSearchResponse fixSlowSearchWithIndex() {
        // Created only the first time, before the search time is measured
        jdbcTemplate.execute("CREATE INDEX IF NOT EXISTS idx_employee_email ON employee (email)");

        return search();
    }
}