package com.hoict.groupware.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user")
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @Column(length = 50, nullable = false)
    private String id;

    @Column(length = 50)
    private String employeeId;

    @Column(length = 100, nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "work_type_code")
    private Code workType;

    @Column(length = 255)
    private String email;

    @Column(length = 20)
    private String phoneNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_code")
    private Code department;

    @Column(length = 7)
    private String hireDate;

    @Column(length = 255)
    private String address;

    @Column(nullable = false)
    private Integer isActive = 1; // 1: 활성, 0: 비활성
}
