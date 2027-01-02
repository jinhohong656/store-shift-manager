package com.mytoy.mytoy.mapper;


import com.mytoy.mytoy.dto.CoverRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CoverRequestMapper {


    int countOpenByShiftId(@Param("shiftId") Long shiftId);

    int insert(CoverRequest coverRequest);



}
