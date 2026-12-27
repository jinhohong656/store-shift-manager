package com.mytoy.mytoy.mapper;

import com.mytoy.mytoy.dto.Shift;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface ShiftMapper {

    int insert(Shift shift);
}
