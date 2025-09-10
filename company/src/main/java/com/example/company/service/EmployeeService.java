package com.example.company.service;

import com.example.company.entity.Employee;
import com.example.company.repo.DepartmentRepository; // Changed import
import com.example.company.repo.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository repository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        List<Employee> employees = repository.findAll();
        logger.info("Found {} employees", employees.size());
        return employees;
    }

    public Optional<Employee> getEmployeeById(Long id) {
        logger.info("Fetching employee by id={}", id);
        Optional<Employee> employee = repository.findById(id);
        if (employee.isPresent()) {
            logger.info("Employee found: {}", employee.get().getName());
        } else {
            logger.warn("Employee not found with id={}", id);
        }
        return employee;
    }

    public List<Employee> getEmployeesByDepartmentName(String name) {
        return repository.findByDepartment_Name(name);
    }

    public Employee saveEmployee(Employee employee) {
        if (employee.getDepartment() == null) {
            throw new RuntimeException("Department must be set before saving employee");
        }
        logger.info("Saving employee: {}", employee.getName());
        Employee saved = repository.save(employee);
        logger.info("Employee saved with id={}", saved.getId());
        return saved;
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        logger.info("Updating employee id={} with data: {}", id, employeeDetails);
        Optional<Employee> optionalEmp = repository.findById(id);
        if (optionalEmp.isPresent()) {
            Employee emp = optionalEmp.get();
            emp.setName(employeeDetails.getName());
            emp.setRole(employeeDetails.getRole());
            emp.setSalary(employeeDetails.getSalary());
            Employee updated = repository.save(emp);
            logger.info("Employee updated with id={}", updated.getId());
            return updated;
        } else {
            logger.warn("Employee not found with id={}", id);
            throw new RuntimeException("Employee not found");
        }
    }

    public void deleteEmployee(Long id) {
        logger.info("Deleting employee with id={}", id);
        if (repository.existsById(id)) {
            repository.deleteById(id);
            logger.info("Employee deleted with id={}", id);
        } else {
            logger.warn("Employee not found with id={}", id);
            throw new RuntimeException("Employee not found");
        }
    }
}

