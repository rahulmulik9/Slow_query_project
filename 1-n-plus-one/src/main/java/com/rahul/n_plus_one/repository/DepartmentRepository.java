package com.rahul.n_plus_one.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import com.rahul.n_plus_one.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    List<Department> findByIdLessThanEqual(Long id);

    @EntityGraph(attributePaths = "employees")
    List<Department> findWithEmployeesByIdLessThanEqual(Long id);
}