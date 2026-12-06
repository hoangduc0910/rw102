package com.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private int id;
    private String userName;
    private String fullName;
    private String email;
    private Department department;
    private Position position;
//
//    public Account(int posId, int depId, String fullName, String email, String username) {
//    }


    public Account(int id, Position position, Department department, String fullName, String email, String userName) {
        this.id = id;
        this.position = position;
        this.department = department;
        this.fullName = fullName;
        this.email = email;
        this.userName = userName;
    }

    public Account(Position position, Department department, String fullName, String email, String userName) {
        this.position = position;
        this.department = department;
        this.fullName = fullName;
        this.email = email;
        this.userName = userName;
    }


}
