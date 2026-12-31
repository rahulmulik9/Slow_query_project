package com.rahul.too_much_data.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rahul.too_much_data.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // Two lists in one query
    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees LEFT JOIN FETCH d.projects WHERE d.id = :id")
    Optional<Department> findWithBothLists(@Param("id") Long id);

    // Query 1: the department with its employees
    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees WHERE d.id = :id")
    Optional<Department> findWithEmployees(@Param("id") Long id);

    // Query 2: the same department with its projects
    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.projects WHERE d.id = :id")
    Optional<Department> findWithProjects(@Param("id") Long id);
}