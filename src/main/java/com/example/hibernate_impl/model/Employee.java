package com.example.hibernate_impl.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
@Table(name = "Employee")
public class Employee {

    @Id
    private Integer empId;

    @Column(name = "empName")
    private String employeeName;

    @ElementCollection
    @CollectionTable(
            name = "Emp_skills",
            joinColumns = @JoinColumn(name = "empId")
    )
    private Set<String> skills;

    @Transient
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "houseName", column = @Column(name = "currHouseName")),
            @AttributeOverride(name = "houseNo", column = @Column(name = "currHouseNo"))
    })
    private EmpAddress currAddress;

    @Transient
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "houseName", column = @Column(name = "perHouseName")),
            @AttributeOverride(name = "houseNo", column = @Column(name = "perHouseNo"))
    })
    private EmpAddress perAddress;

    @Column(name = "salary")
    @Transient
    private String employeeSalary;

    @Transient
    private String age;

    @Convert(converter = BooleanToStringConverter.class)
    @Column(nullable = true)
    @Transient
    private Boolean isActive;
}
