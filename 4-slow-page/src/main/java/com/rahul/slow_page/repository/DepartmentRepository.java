package com.rahul.too_much_data.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;
import com.rahul.too_much_data.entity.Department;

import jakarta.persistence.QueryHint;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // The hint brings back the behaviour before Hibernate 7.4
    //after 7.4 they have fix this issue
    @QueryHints(@QueryHint(name = "org.hibernate.limitInMemory", value = "true"))
    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees ORDER BY d.id")
    List<Department> findPageInMemory(Pageable pageable);



    // Query 1: only the ids of this page, no join, so LIMIT works correctly
    @Query("SELECT d.id FROM Department d ORDER BY d.id")
    List<Long> findPageIds(Pageable pageable);

    // Query 2: the data of only these departments, no paging
    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees WHERE d.id IN :ids ORDER BY d.id")
    List<Department> findWithEmployeesByIds(@Param("ids") List<Long> ids);
}