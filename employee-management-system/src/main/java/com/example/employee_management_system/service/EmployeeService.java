package com.example.employee_management_system.service;

import com.example.employee_management_system.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);
    void deleteEmployee(Long id);
    Employee findEmployeeByEmail(String email);
}
