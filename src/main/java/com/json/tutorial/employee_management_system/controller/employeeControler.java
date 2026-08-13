package com.json.tutorial.employee_management_system.controller;



import com.json.tutorial.employee_management_system.dto.ResponseDTO;
import com.json.tutorial.employee_management_system.entity.Employee;
import com.json.tutorial.employee_management_system.service.EmployeeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee_management")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "User", description = "API's for user in the system")
public class employeeControler {

    private final EmployeeService employeeService;

    @PostMapping("/registration")
    public ResponseEntity<ResponseDTO> addemployee(@Valid @RequestBody com.bookstore.dto.EmployeeDTO dto) {
        Employee employee = employeeService.addEmployee(dto);
        ResponseDTO response = new ResponseDTO("employee add successfully!", employee);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
