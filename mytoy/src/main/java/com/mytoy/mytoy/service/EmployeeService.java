package com.mytoy.mytoy.service;

import com.mytoy.mytoy.dto.Employee;
import com.mytoy.mytoy.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

    public List<Employee> findAll() {

        List<Employee> list = employeeMapper.findAll();

        return list;
    }

//    public Employee addEmployee(String name) {
//        Employee employee = new Employee();
//        employee.setName(name);
//        employeeMapper.insert(employee);
//        return employee;
//    }

    public Employee addEmployee(String name, String jobTitleId, String jobPartId) {
        Employee employee = new Employee();
        employee.setName(name);
        employee.setJobTitleId(jobTitleId);
        employee.setJobPartId(jobPartId);
        employeeMapper.insertWithRank(employee);
        return employee;
    }
}