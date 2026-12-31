package com.rahul.too_much_data.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    @Override
    @Transactional
    public void run(String... args) {
        if (isEmpty("department")) {
            // 1,000 departments
            jdbcTemplate.update("""
                    INSERT INTO department (name)
                    SELECT 'Department ' || n
                    FROM generate_series(1, 1000) AS n
                    """);

            // 1,00,000 employees, 100 in each department
            jdbcTemplate.update("""
                    INSERT INTO employee (name, email, salary, department_id)
                    SELECT 'Employee ' || n,
                           'employee' || n || '@example.com',
                           30000 + (n % 50) * 1000,
                           (n - 1) / 100 + 1
                    FROM generate_series(1, 100000) AS n
                    """);
        }

        if (isEmpty("project")) {
            // 10,000 projects, 10 in each department
            jdbcTemplate.update("""
                    INSERT INTO project (name, department_id)
                    SELECT 'Project ' || n, (n - 1) / 10 + 1
                    FROM generate_series(1, 10000) AS n
                    """);
            System.out.println("Projects loaded");
        }

        // Update the table statistics, so PostgreSQL chooses good query plans
        jdbcTemplate.execute("ANALYZE");
    }

    private boolean isEmpty(String table) {
        return jdbcTemplate.queryForObject("SELECT count(*) FROM " + table, Long.class) == 0;
    }
}