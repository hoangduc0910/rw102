package com.backend.service.impl;

import com.backend.repository.IQLDepartmentRepository;
import com.backend.repository.impl.QLDepartmentRepositoryImpl;
import com.backend.service.IQLDepartmentService;
import com.entity.Department;

import java.util.List;

public class QLDepartmentServiceImpl implements IQLDepartmentService {

    private IQLDepartmentRepository repository;

    public QLDepartmentServiceImpl (){
        repository = new QLDepartmentRepositoryImpl();
    }

    @Override
    public List<Department> findAll() {
        return repository.findAll();
    }

    @Override
    public List<Department> findByDepartmentName(String name) {
        return repository.findByDepartmentName(name);
    }

    @Override
    public boolean deleteDepartmentByName(String name) {
        return repository.deleteDepartmentByName(name);
    }

    @Override
    public boolean updateDepById(int departmentId, String name) {
        return repository.updateDepById(departmentId, name);
    }
}
