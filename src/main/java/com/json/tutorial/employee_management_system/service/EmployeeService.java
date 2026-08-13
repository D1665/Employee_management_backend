package com.json.tutorial.employee_management_system.service;

import com.json.tutorial.employee_management_system.entity.Employee;
import com.json.tutorial.employee_management_system.repository.employeeRepo;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.View;

@Service
@RequiredArgsConstructor

public class EmployeeService {


    private final employeeRepo emp;
    public Employee addEmployee(com.bookstore.dto.EmployeeDTO dto) {

        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setAddress(dto.getAddress());
        employee.setCity(dto.getCity());
        employee.setState(dto.getState());
        employee.setZip(dto.getZip());
        employee.setPhoneNum(dto.getPhoneNum());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setDesignation(dto.getDesignation());



        return emp.save(employee);
    }

}
