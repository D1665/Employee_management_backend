package com.bookstore.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {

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