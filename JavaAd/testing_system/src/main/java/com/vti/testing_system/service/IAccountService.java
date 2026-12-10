package com.vti.testing_system.service;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.form.AccountForm;

import java.util.List;

public interface IAccountService {
    List<AccountDTO> findAll();

    AccountDTO findById(Integer id);


    List<AccountDTO> findByUsername(String username);

    void deleteById(Integer id);

    void createAccount(AccountForm form);

    void updateAccount(Integer id, AccountForm form);
}
