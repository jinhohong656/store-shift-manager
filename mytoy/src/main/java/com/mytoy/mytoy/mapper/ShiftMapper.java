package com.mytoy.mytoy.mapper;

import com.mytoy.mytoy.dto.Shift;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;


@Mapper
public interface ShiftMapper {

    int insert(Shift shift);

    int sumMinutes(@Param("employeeId") Long employeeId,
                   @Param("from") LocalDateTime from,
                   @Param("to") LocalDateTime to);

    int countOverlap(@Param("employeeId") Long employeeId,
                     @Param("startAt") LocalDateTime startAt,
                     @Param("endAt") LocalDateTime endAt);

    Shift findByIdForUpdate(@Param("shiftId") Long shiftId);
}
