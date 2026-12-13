package com.vti.testing_system.dto;

import com.vti.testing_system.entity.Account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountDTO {
    private Integer id;
    private String username;
    private String fullName;
    private String email;
    private String departmentName;
    private String positionName;

    private Integer departmentId;
    private Integer positionId;
    public AccountDTO(Account account){
        this.id = account.getId();
        this.username = account.getUsername();
        this.fullName = account.getFullName();
        this.email = account.getEmail();
//        if (Objects.nonNull(account.getDepartment())){
//            this.departmentName = account.getDepartment().getName();
//        }
//        if (Objects.nonNull(account.getPosition())){
//            this.positionName = account.getPosition().getName().toString();
//        }
        if (Objects.nonNull(account.getDepartment())){
            this.departmentId = account.getDepartment().getId();
            this.departmentName = account.getDepartment().getName();
        }
        if (Objects.nonNull(account.getPosition())){
            this.positionId = account.getPosition().getId();
            this.positionName = account.getPosition().getName().toString();
        }
    }
}
