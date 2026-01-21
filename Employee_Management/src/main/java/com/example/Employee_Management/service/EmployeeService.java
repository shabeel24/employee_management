package com.example.Employee_Management.service;

import java.util.List;

import com.example.Employee_Management.entity.Employee;

public interface EmployeeService {
	Employee addEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    List<Employee> getAllActiveEmployees();

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}
