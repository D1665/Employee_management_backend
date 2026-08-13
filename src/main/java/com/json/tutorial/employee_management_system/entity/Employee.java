package com.json.tutorial.employee_management_system.entity;





import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employee")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(length = 2000)
    private String address;

    @Column(length = 2000)
    private String city;

    @Column(length = 2000)
    private String state;


    @Column(nullable = false)
    private Integer zip;

    @Column(nullable = false)
    private Double phoneNum;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String department;
    @Column(nullable = false)
    private String designation;




}