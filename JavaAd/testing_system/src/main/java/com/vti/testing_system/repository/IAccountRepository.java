package com.vti.testing_system.repository;

import com.vti.testing_system.entity.Account;
import com.vti.testing_system.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IAccountRepository extends JpaRepository<Account, Integer> {
    List<Account> findByUsernameContains(String username);
}
