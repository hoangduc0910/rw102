package com.vti.testing_system.controller;

import com.vti.testing_system.entity.Account;
import com.vti.testing_system.entity.Department;
import com.vti.testing_system.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class AccountController {
    @Autowired
    private IAccountService accountService;

    @GetMapping("api/v1/accounts")
    public List<Account> findAll() {
        return accountService.findAll();
    }

    @GetMapping("api/v1/accounts/{acc-id}") //localhost:8080/api/v1/accounts/1
    public Account findById(@PathVariable(name = "acc-id" ) Integer id) {
        return accountService.findById(id);
    }

    @GetMapping("api/v1/accounts/search") //localhost:8080/api/v1/accounts/search?username=sa
    public List<Account> findByUsername(@RequestParam(name = "username") String username) {
        return accountService.findByUsername(username);
    }

    @DeleteMapping("api/v1/accounts/{id}")
    public void deleteById(@PathVariable(name = "id" ) Integer id) {
        accountService.deleteById(id);
    }

    @PostMapping("api/v1/accounts")
    public void createDepartment(@RequestBody Account account) {
        accountService.createAccount(account);
    }

    @PutMapping("api/v1/accounts/{id}")
    public void updateAccount(@PathVariable Integer id, @RequestBody Account accountUpdate) {
        accountService.updateAccount(id, accountUpdate);
    }

}
