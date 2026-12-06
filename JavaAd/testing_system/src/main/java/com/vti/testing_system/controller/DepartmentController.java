package com.vti.testing_system.controller;

import com.vti.testing_system.entity.Department;
import com.vti.testing_system.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*") //Cho các domain khác call api tơi
public class DepartmentController {

    @Autowired
    private IDepartmentService departmentService;

    @GetMapping("api/v1/departments")
    public List<Department> findAll() {
        return departmentService.findAll();
    }

    //Tìm theo id (do id là khóa chính nên chỉ trả về department ko dùng list)
    @GetMapping("api/v1/departments/{dep-id}") //localhost:8080/api/v1/departments/1
    public Department findById(@PathVariable(name = "dep-id" ) Integer id) {
        return departmentService.findById(id);
    }

    //Tìm kiếm gần đúng theo tên -> có thể trả ra nhiê kqua nên dùng list
    @GetMapping("api/v1/departments/search") //localhost:8080/api/v1/departments/search?name=sa
    public List<Department> findByName(@RequestParam(name = "name") String name) {
        return departmentService.findByName(name);
    }

    //Xóa theo id
    @DeleteMapping("api/v1/departments/{id}")
    public void deleteById(@PathVariable(name = "id" ) Integer id) {
         departmentService.deleteById(id);
    }

    //Tạo department
    @PostMapping("api/v1/departments")
    public void createDepartment(@RequestBody Department department) {
        departmentService.createDepartment(department);
    }

    //Update thông tin department theo id
    @PutMapping("api/v1/departments/{id}")
    public void updateDepartment(@PathVariable Integer id, @RequestBody Department departmentUpdate) {
        departmentService.updateDepartment(id, departmentUpdate);
    }
}
