package com.vbd.controller;

import com.vbd.entity.Employee;
import com.vbd.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;


    @PostMapping("/save")
    public ResponseEntity<Employee> signUp(@RequestBody  Employee employee)
    {
        return  ResponseEntity.ok(employeeService.signUp(employee));
    }

    @GetMapping("/findall")
    public ResponseEntity<List<Employee>> findAll()
    {
        return ResponseEntity.ok(employeeService.findAll());
    }

    @GetMapping("/findbyid/{empId}")
    public ResponseEntity<Optional<Employee>> finbyId(@PathVariable int empId)
    {
        return  ResponseEntity.ok(employeeService.findById(empId));
    }

}
