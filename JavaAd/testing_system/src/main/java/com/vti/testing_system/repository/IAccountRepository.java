package com.vti.testing_system.repository;

import com.vti.testing_system.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAccountRepositoryImpl extends JpaRepository<Account, Integer> {
}
