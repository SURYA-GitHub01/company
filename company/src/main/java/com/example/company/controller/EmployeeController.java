package com.example.company.controller;

import com.example.company.entity.Employee;
import com.example.company.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@Tag(name = "Employee Details" , description = "Using Swagger")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService service;

    @GetMapping
    @Operation(summary = "Get all employees")
    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        List<Employee> employees = service.getAllEmployees();
        logger.info("Returned {} employees", employees.size());
        return employees;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get employee by ID")
    public Employee getEmployeeById(@PathVariable Long id) {
        logger.info("Fetching employee with ID: {}", id);
        Employee employee = service.getEmployeeById(id).orElseThrow(()-> {
            logger.warn("Employee with ID: {} not found", id);
            return new RuntimeException("Employee not found");
        });
        logger.info("Found employee with id {}: {}", id, employee.getName());
        return employee;
    }

    @GetMapping("/department/name/{name}")
    @Operation(summary = "Get all employees by department name")
    public List<Employee> getEmployeesByDepartmentName(@PathVariable String name) {
        logger.info("Fetching employees by department name: {}", name);
        return service.getEmployeesByDepartmentName(name);
    }

    @PostMapping
    @Operation(summary = "Create a new employee")
    public Employee createEmployee(@RequestBody Employee employee) {
        logger.info("Request received to create employee: {}", employee.getName());
        return service.saveEmployee(employee);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing employee")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        logger.info("Request received to update employee with ID: {}", id);
        return service.updateEmployee(id, employeeDetails);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an employee by ID")
    public void deleteEmployee(@PathVariable Long id) {
        logger.info("Request received to delete employee with ID: {}", id);
        service.deleteEmployee(id);
    }
}