package com.example.service;

import com.example.dto.EmployeeDto;

public interface EmployeeService {

    EmployeeDto createEmployeeDetails(EmployeeDto employeeDto);

    String DeleteEmployee(long empId);

    EmployeeDto updateEmployee(EmployeeDto employeeDto, long empId);
}
