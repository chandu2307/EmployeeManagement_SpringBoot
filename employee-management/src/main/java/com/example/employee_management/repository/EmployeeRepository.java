package com.example.employee_management.repository;

import com.example.employee_management.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    // JpaRepository(entityname , primarykey type)
    //CRUD operations

    //Custom finders
    Optional<Employee> findByEmail(String email);
}
