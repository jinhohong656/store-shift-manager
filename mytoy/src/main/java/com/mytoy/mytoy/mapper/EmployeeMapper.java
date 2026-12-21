package com.mytoy.mytoy.mapper;

import com.mytoy.mytoy.dto.Employee;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    List<Employee> findAll();

    int insert(Employee employee);

    int insertWithRank(Employee employee);
}