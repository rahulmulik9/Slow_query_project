package com.rahul.slow_page.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

import com.rahul.slow_page.entity.Department;

import jakarta.persistence.QueryHint;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // The hint brings back the behaviour before Hibernate 7.4
    @QueryHints(@QueryHint(name = "org.hibernate.limitInMemory", value = "true"))
    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees ORDER BY d.id")
    List<Department> findPageInMemory(Pageable pageable);
}