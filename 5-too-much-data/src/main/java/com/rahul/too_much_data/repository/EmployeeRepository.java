package com.rahul.too_much_data.repository;

import com.rahul.too_much_data.dto.EmployeeNameDto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.rahul.too_much_data.entity.Employee;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Only two columns, and no entity is created
    @Query("SELECT new com.rahul.too_much_data.dto.EmployeeNameDto(e.id, e.name) FROM Employee e")
    List<EmployeeNameDto> findAllNames();
}