package com.rahul.lazy_exception.config;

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
        Long count = jdbcTemplate.queryForObject("SELECT count(*) FROM department", Long.class);
        if (count > 0) {
            System.out.println("Data already exists, nothing to load");
            return;
        }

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

        // Update the table statistics, so PostgreSQL chooses good query plans
        jdbcTemplate.execute("ANALYZE");

        System.out.println("Data loaded");
    }
}