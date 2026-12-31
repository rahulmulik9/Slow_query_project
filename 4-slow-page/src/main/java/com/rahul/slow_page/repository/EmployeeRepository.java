package com.rahul.too_much_data.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.rahul.too_much_data.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findAllByOrderByIdAsc(Pageable pageable);

    List<Employee> findTop20ByIdGreaterThanOrderByIdAsc(Long lastId);
}