package com.mytoy.mytoy.controller;

import com.mytoy.mytoy.dto.Employee;
import com.mytoy.mytoy.mapper.EmployeeMapper;
import com.mytoy.mytoy.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeTestController {

    private final EmployeeService employeeService;

    public EmployeeTestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee> employees() {
        return employeeService.findAll();
    }

//    @PostMapping("/employees")
//    public Employee addEmployee(@RequestParam String name) {
//        return employeeService.addEmployee(name);
//    }

    @PostMapping("/add-employees")
    public Employee addEmployee(@RequestParam String name, @RequestParam String jobTitleId, @RequestParam String jobPartId) {
        return employeeService.addEmployee(name, jobTitleId, jobPartId);
    }

}