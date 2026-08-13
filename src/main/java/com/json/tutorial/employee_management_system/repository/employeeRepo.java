package com.json.tutorial.employee_management_system.repository;


import com.json.tutorial.employee_management_system.entity.Employee;
import com.json.tutorial.employee_management_system.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface employeeRepo extends JpaRepository<Employee, Long> {

}