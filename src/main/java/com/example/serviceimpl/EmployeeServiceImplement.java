package com.example.serviceimpl;

import com.example.dto.EmployeeDto;
import com.example.repository.EmpRepository;
import com.example.service.EmployeeService;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImplement implements EmployeeService {

    private EmpRepository empRepository;

    public EmployeeServiceImplement(EmpRepository empRepository) {
        this.empRepository = empRepository;
    }

    @Override
    public EmployeeDto createEmployeeDetails(EmployeeDto employeeDto) {
        return null;
    }

    @Override
    public String DeleteEmployee(long empId) {
        return null;
    }

    @Override
    public EmployeeDto updateEmployee(EmployeeDto employeeDto, long empId) {
        return null;
    }


}
