package com.vti.testing_system.controller;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.entity.Department;
import com.vti.testing_system.form.AccountForm;
import com.vti.testing_system.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class AccountController {
    @Autowired
    private IAccountService accountService;

    //lấy ra toàn bộ theo phân trang
    @GetMapping("api/v1/accounts")
    public Page<AccountDTO> findAll(Pageable pageable) {
        return accountService.findAll(pageable);
    }

    @GetMapping("api/v1/accounts/{acc-id}") //localhost:8080/api/v1/accounts/1
    public AccountDTO findById(@PathVariable(name = "acc-id" ) Integer id) {
        return accountService.findById(id);
    }

    @GetMapping("api/v1/accounts/search") //localhost:8080/api/v1/accounts/search?username=sa
    public List<AccountDTO> findByUsername(@RequestParam(name = "username") String username) {
        return accountService.findByUsername(username);
    }

    @DeleteMapping("api/v1/accounts/{id}")
    public void deleteById(@PathVariable(name = "id" ) Integer id) {
        accountService.deleteById(id);
    }

    @PostMapping("api/v1/accounts")
    public void createDepartment(@RequestBody AccountForm form) {
        accountService.createAccount(form);
    }

    @PutMapping("api/v1/accounts/{id}")
    public void updateAccount(@PathVariable Integer id, @RequestBody AccountForm form) {
        accountService.updateAccount(id, form);
    }

}
