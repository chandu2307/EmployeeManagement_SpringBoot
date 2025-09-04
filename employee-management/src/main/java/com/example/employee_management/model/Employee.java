/*
    Source Code : Entity Model
    Contains Schemas for the Employee Management App
*/

package com.example.employee_management.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id; //primary key

    @Column(nullable = false)
    private String name; // name should not be Null

    @Column(nullable = false, unique = true)
    private String email; // email should not be Null and should be Unique

    private String department;

}
