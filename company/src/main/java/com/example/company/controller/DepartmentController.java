package com.example.company.controller;

import com.example.company.entity.Department;
import com.example.company.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@Tag(name = "Department Details", description = "Department CRUD operations")
public class DepartmentController {

    private static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);

    @Autowired
    private DepartmentService service;

    @PostMapping
    @Operation(summary = "Create a new department")
    public Department createDepartment(@RequestBody Department department) {
        logger.info("Request received to create department: {}", department.getName());
        return service.saveDepartment(department);
    }

    @GetMapping
    @Operation(summary = "Get all departments")
    public List<Department> getAllDepartments() {
        logger.info("Request received to fetch all departments");
        return service.getAllDepartments();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get department by ID")
    public Department getDepartmentById(@PathVariable Long id) {
        logger.info("Request received to fetch department with ID: {}", id);
        return service.getDepartmentById(id);
    }
}

