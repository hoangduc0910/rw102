package com.vti.testing_system.entity;

import com.vti.testing_system.enums.PositionName;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "position")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //AUTO_INCREMENT
    @Column(name = "position_id")
    private Integer id;

    @Column(name = "position_name")
    @Enumerated(EnumType.STRING)
    private PositionName name;
}
