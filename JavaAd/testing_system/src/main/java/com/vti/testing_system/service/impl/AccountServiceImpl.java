package com.vti.testing_system.service.impl;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.entity.Department;
import com.vti.testing_system.entity.Position;
import com.vti.testing_system.form.AccountForm;
import com.vti.testing_system.repository.IAccountRepository;
import com.vti.testing_system.repository.IDepartmentRepository;
import com.vti.testing_system.repository.IPositionRepository;
import com.vti.testing_system.service.IAccountService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class AccountServiceImpl implements IAccountService {
    @Autowired
    private IAccountRepository accountRepository;

    @Autowired
    private IDepartmentRepository departmentRepository;

    @Autowired
    private IPositionRepository positionRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Page<AccountDTO> findAll(Pageable pageable) {
        //tìm các ptu theo phân trang
        Page<Account> accountPage = accountRepository.findAll(pageable);
        //Chuyển từ page<account> -> page<accountDTO>
        return accountPage.map(acc -> modelMapper.map(acc, AccountDTO.class));

        }

    @Override
    public AccountDTO findById(Integer id) {
        Account account =  accountRepository.findById(id).orElse(null);
        if (Objects.nonNull(account)){
            AccountDTO dto = modelMapper.map(account, AccountDTO.class);
            return dto;
            }
        return null;
    }

    @Override
    public List<AccountDTO> findByUsername(String username) {
        List<Account> accounts = accountRepository.findByUsernameContains(username);
        List<AccountDTO> accountDTOS = accounts.stream()
                .map(acc -> modelMapper.map(acc, AccountDTO.class))
                .toList();
        return accountDTOS;
    }

    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }

    @Override
    public void createAccount(AccountForm form) {
        //Tạo ra 1 account từ form
        Account account = new Account();
        account.setUsername(form.getUsername());
        account.setFullName(form.getFullName());
        account.setEmail(form.getEmail());
        //department, position tìm theo id đưa vào form
        if (form.getDepartmentId() != null){
            Department department = departmentRepository.findById(form.getDepartmentId()).orElse(null);
            if (department != null){
                account.setDepartment(department);
            }else {
                throw new RuntimeException("Department ID không tồn tại");
            }
        }

        if (form.getPositionId() != null){
            Position position = positionRepository.findById(form.getPositionId()).orElse(null);
            if (position != null){
                account.setPosition(position);
            }else {
                throw new RuntimeException("Position ID không tồn tại");
            }
        }

        //Lưu
        accountRepository.save(account);
    }

    @Override
    public void updateAccount(Integer id, AccountForm form) {
            //Kiểm tra tồn tại account
            if (accountRepository.existsById(id)){
                //tìm department
                Account account = accountRepository.findById(id).get();
                //Set name cho department đó
                account.setUsername(form.getUsername());
                account.setFullName(form.getFullName());
                account.setEmail(form.getEmail());
                //department, position tìm theo id đưa vào form
                if (form.getDepartmentId() != null){
                    Department department = departmentRepository.findById(form.getDepartmentId()).orElse(null);
                    if (department != null){
                        account.setDepartment(department);
                    }else {
                        throw new RuntimeException("Department ID không tồn tại");
                    }
                }

                if (form.getPositionId() != null){
                    Position position = positionRepository.findById(form.getPositionId()).orElse(null);
                    if (position != null){
                        account.setPosition(position);
                    }else {
                        throw new RuntimeException("Position ID không tồn tại");
                    }
                }
                //Lưu lại
                accountRepository.save(account);
            }else {
                throw new RuntimeException("ID không tồn tại");
            }
        }
}
