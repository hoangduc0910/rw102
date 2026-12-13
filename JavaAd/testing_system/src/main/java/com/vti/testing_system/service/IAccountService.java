package com.vti.testing_system.service;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.form.AccountForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IAccountService {
    Page<AccountDTO> findAll(Pageable pageable);

    AccountDTO findById(Integer id);


    List<AccountDTO> findByUsername(String username);

    void deleteById(Integer id);

    void createAccount(AccountForm form);

    void updateAccount(Integer id, AccountForm form);
}
