package com.vti.testing_system.service.impl;

import com.vti.testing_system.entity.Account;
import com.vti.testing_system.entity.Department;
import com.vti.testing_system.repository.IAccountRepository;
import com.vti.testing_system.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements IAccountService {
    @Autowired
    private IAccountRepository accountRepository;

    @Override
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Override
    public Account findById(Integer id) {
        return accountRepository.findById(id).get();
    }

    @Override
    public List<Account> findByUsername(String username) {
        return accountRepository.findByUsernameContains(username);
    }

    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }

    @Override
    public void createAccount(Account account) {
        accountRepository.save(account);
    }

    @Override
    public void updateAccount(Integer id, Account accountUpdate) {
        //Kiểm tra tồn tại account
        if (accountRepository.existsById(id)){
            //tìm department
            Account account = accountRepository.findById(id).get();
            //Set name cho department đó
            account.setUsername(accountUpdate.getUsername());
            account.setFullName(accountUpdate.getFullName());
            account.setEmail(accountUpdate.getEmail());
            account.setDepartment(accountUpdate.getDepartment());
            //Lưu lại
            accountRepository.save(account);
        }else {
            throw new RuntimeException("ID không tồn tại");
        }
    }


}
