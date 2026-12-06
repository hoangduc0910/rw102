package com.vti.testing_system.service;

import com.vti.testing_system.entity.Department;

import java.util.List;

public interface IDepartmentService {
    List<Department> findAll();

    Department findById(Integer id);

    List<Department> findByName(String name);

    void deleteById(Integer id);

    void createDepartment(Department department);

    void updateDepartment(Integer id, Department departmentUpdate);
}
