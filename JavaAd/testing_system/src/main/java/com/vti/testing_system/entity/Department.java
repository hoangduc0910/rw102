package com.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "department")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Department {

    @Id //Khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) //AUTO_INCREMENT
    @Column(name = "department_id")//Sẽ mapping với column có tên department_id trong bảng
    private Integer id;

    @Column(name = "department_name", length = 100, nullable = false, unique = true)
    private String name;

//    @OneToMany(mappedBy = "department", fetch = FetchType.EAGER)
//    List<Account> accounts;//Danh sách các account thuộc phòng ban này
}
