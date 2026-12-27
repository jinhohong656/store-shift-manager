package com.mytoy.mytoy.mapper;

import com.mytoy.mytoy.dto.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    List<Employee> findAll();

    int insertEmployee(Employee employee);

    //int insertWithRank(Employee employee);

    Employee findByIdForUpdate(@Param("id") Long id);
}