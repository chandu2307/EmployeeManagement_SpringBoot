package com.example.employee_management.controller;

import com.example.employee_management.dto.PagedResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import com.example.employee_management.model.Employee;
import com.example.employee_management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;


// ------------------- Base URL for Employee -----------------------------
@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee Management" , description = "APIs for Managing Employees")
public class EmployeeController {
    /*
            Base URL for Employee Entity
     */
    @Autowired
    private EmployeeService service;

    // ------------ create endpoint -----------

    @Operation(summary = "Create a new Employee")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Employee created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Employee.class)
                    )),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid input"),
            @ApiResponse(
                    responseCode = "500",
                    description = "Server Timeout")
    })
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        Employee saved = service.saveEmployee(employee);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    // --- Fetch Data with pagination ----------
    @Operation(summary = "Get All Employees")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Ok",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Employee.class)
                    )
            )
    })
    @GetMapping
    public ResponseEntity<PagedResponse<Employee>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){
                PagedResponse<Employee> response = service.getAllEmployees(page,size);
                return new ResponseEntity<>(response,HttpStatus.OK);
    }



    // -------------- Delete EmployeeById --------------------------

    @Operation(summary = "Delete Employee By Id")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Ok",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Employee.class)
                    )
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String , String>> deleteEmployee(@PathVariable Long id){
        boolean deleted = service.deleteEmployee(id);
        Map<String , String> response = new HashMap<>();
        String message  = deleted
                ? "Employee with ID " + id + " Deleted successfully"
                : "Employee with ID " + id + "Not Found";
        response.put("message",message);
        return new ResponseEntity<>(response,deleted ? HttpStatus.OK : HttpStatus.NOT_FOUND);
    }

    //  --- Deprecated No longer Available -----------------------
    // -------------  Get Employee By Email --------------------

    @Deprecated
    @Operation(
            summary = "Get Employee by Email",
            description = "This endpoint is deprecated",
            deprecated = true
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Ok",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Employee.class)
                    )
            )
    })
    @GetMapping("/email/{email}")
    public ResponseEntity<Employee> getEmployeeByEmail(@PathVariable String email){
        Optional<Employee> emp = service.getEmployeeByEmail(email);

        return emp.map(e -> new ResponseEntity<>(e,HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
