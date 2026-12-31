package com.rahul.lazy_exception.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import com.rahul.lazy_exception.entity.Department;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    List<Department> findByIdLessThanEqual(Long id);

    @EntityGraph(attributePaths = "employees")
    List<Department> findWithEmployeesByIdLessThanEqual(Long id);

    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees WHERE d.id <= :id")
    List<Department> findWithJoinFetch(@Param("id") Long id);
}