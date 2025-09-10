package com.example.company.service;

import com.example.company.entity.Department;
import com.example.company.repo.DepartmentRepository; // Changed import
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private static final Logger logger = LoggerFactory.getLogger(DepartmentService.class);

    @Autowired
    private DepartmentRepository departmentRepository;

    public Department saveDepartment(Department department) {
        logger.info("Saving new department: {}", department.getName());
        Department saved = departmentRepository.save(department);
        logger.info("Department saved with ID: {}", saved.getDeptId());
        return saved;
    }

    public List<Department> getAllDepartments() {
        logger.info("Fetching all departments");
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        logger.info("Fetching department with ID: {}", id);
        return departmentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Department with ID {} not found", id);
                    return new RuntimeException("Department not found");
                });
    }
}
