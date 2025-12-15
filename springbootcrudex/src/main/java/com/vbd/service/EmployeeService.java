package com.vbd.service;

import com.vbd.entity.Employee;
import com.vbd.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee signUp(Employee employee)
    {
        return employeeRepository.save(employee);
    }

    public Optional<Employee> findById(int empId)
    {
        return employeeRepository.findById(empId);
    }

    public List<Employee> findAll()
    {
        return employeeRepository.findAll();
    }

    public Employee update(int empId, Employee employee)
    {
        return employeeRepository.save(employee);
    }

    public void deleteById(int empId)
    {
        employeeRepository.deleteById(empId);
    }
}
