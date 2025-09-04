package com.example.employee_management.service;

import com.example.employee_management.dto.PagedResponse;
import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    // Service Layer Has Core Business Logic
    @Autowired
    private EmployeeRepository repository;

    // -------------- create or update ----------------------
    public Employee saveEmployee(Employee emp){
        /*
            Method to create or update Employee record
         */
        return repository.save(emp);
    }

    // ---------- read with pagination --------------------
    public PagedResponse<Employee> getAllEmployees(int page , int size){
        Page<Employee> employeePage = repository.findAll(PageRequest.of(page,size));
        List<Employee> employees = employeePage.getContent();

        // find nxt page url
        String nextPageUrl = null;
        if(employeePage.hasNext()){
            nextPageUrl = "/api/employees?page=" + (page + 1) + "&size=" + size;
        }

        // Output Response format
        PagedResponse<Employee> response = new PagedResponse<>();
        response.setPageNumber(page);
        response.setPageSize(size);
        response.setTotalNumberOfPages(employeePage.getTotalPages());
        response.setTotalNumberOfRecords(employeePage.getTotalElements());
        response.setNextPageUrl(nextPageUrl);
        response.setResults(employees);
        response.setMessages(Collections.singletonList("Fetched Records Successfully"));

        return response;
    }
    // ---------- read with out pagination -----------------
    public List<Employee> getAllEmployees_nopagination(){
        return repository.findAll();
    }

    // --------- get Employee by ID --------------------
    public Optional<Employee> getEmployeeById(Long id){
        return repository.findById(id);
    }

    // ---------- get Employee by Email ---------------------
    public Optional<Employee> getEmployeeByEmail(String email){
        return repository.findByEmail(email);
    }

    // ------------ Delete Emplpyee by ID ----------------
    public boolean deleteEmployee(Long id){
        if(repository.existsById(id)){
            repository.deleteById(id);
            return true; // deleted successfully
        } else{
            return false;
        }
    }


}
