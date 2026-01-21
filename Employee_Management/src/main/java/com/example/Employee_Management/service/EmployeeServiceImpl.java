package com.example.Employee_Management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Employee_Management.entity.Employee;
import com.example.Employee_Management.entity.Status;
import com.example.Employee_Management.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employee addEmployee(Employee employee) {

        if (repository.findByEmail(employee.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        employee.setStatus(Status.ACTIVE);
        return repository.save(employee);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Override
    public List<Employee> getAllActiveEmployees() {
        return repository.findByStatus(Status.ACTIVE);
    }

    @Override
    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee existing = getEmployeeById(id);

        existing.setName(updatedEmployee.getName());
        existing.setDept(updatedEmployee.getDept());
        existing.setSalary(updatedEmployee.getSalary());

        return repository.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employee.setStatus(Status.INACTIVE);
        repository.save(employee);
    }
}
