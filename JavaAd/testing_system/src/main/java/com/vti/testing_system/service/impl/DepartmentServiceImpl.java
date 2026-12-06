package com.vti.testing_system.service.impl;

import com.vti.testing_system.entity.Department;
import com.vti.testing_system.repository.IDepartmentRepository;
import com.vti.testing_system.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements IDepartmentService {

    @Autowired
    private IDepartmentRepository departmentRepository;

    @Override
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Department findById(Integer id) {
        return departmentRepository.findById(id).get();
    }

    @Override
    public List<Department> findByName(String name) {
        return departmentRepository.findByNameContains(name);
    }

    @Override
    public void deleteById(Integer id) {
        departmentRepository.deleteById(id);
    }

    @Override
    public void createDepartment(Department department) {
        departmentRepository.save(department );
    }

    @Override
    public void updateDepartment(Integer id, Department departmentUpdate) {
        //Kiểm tra tồn tại department
        if (departmentRepository.existsById(id)){
            //tìm department
            Department department = departmentRepository.findById(id).get();
            //Set name cho department đó
            department.setName(departmentUpdate.getName());
            //Lưu lại
            departmentRepository.save(department);
        }else {
            throw new RuntimeException("ID không tồn tại");
        }

    }
}
