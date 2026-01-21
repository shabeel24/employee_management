package com.example.Employee_Management.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.Employee_Management.entity.Employee;
import com.example.Employee_Management.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // Add Employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return service.addEmployee(employee);
    }

    // Fetch Employee by ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable("id") Long id) {
        return service.getEmployeeById(id);
    }

    // Fetch all ACTIVE employees
    @GetMapping("/active")
    public List<Employee> getActiveEmployees() {
        return service.getAllActiveEmployees();
    }

    // Update Employee
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable("id") Long id,
                                   @RequestBody Employee employee) {
        return service.updateEmployee(id, employee);
    }

    // Soft Delete Employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable("id") Long id) {
        service.deleteEmployee(id);
        return "Employee marked as INACTIVE";
    }
}
