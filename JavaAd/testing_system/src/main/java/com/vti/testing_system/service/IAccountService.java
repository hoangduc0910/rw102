package com.vti.testing_system.service;

import com.vti.testing_system.entity.Account;

import java.util.List;

public interface IAccountService {
    List<Account> findAll();

    Account findById(Integer id);


    List<Account> findByUsername(String username);

    void deleteById(Integer id);

    void createAccount(Account account);

    void updateAccount(Integer id, Account accountUpdate);
}
