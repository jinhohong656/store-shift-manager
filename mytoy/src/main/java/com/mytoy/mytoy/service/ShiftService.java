package com.mytoy.mytoy.service;


import com.mytoy.mytoy.dto.Employee;
import com.mytoy.mytoy.dto.Shift;
import com.mytoy.mytoy.dto.emum.EmployeeStatus;
import com.mytoy.mytoy.mapper.EmployeeMapper;
import com.mytoy.mytoy.mapper.ShiftMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ShiftService {

    private static final int MAX_WEEKLY_HOURS = 52;

    private final ShiftMapper shiftMapper;
    private final EmployeeMapper employeeMapper;

    public ShiftService(ShiftMapper shiftMapper, EmployeeMapper employeeMapper) {
        this.shiftMapper = shiftMapper;
        this.employeeMapper = employeeMapper;
    }

    @Transactional
    public Shift addShift(Shift shift){


        Employee employee = employeeMapper.findByIdForUpdate(shift.getEmployeeId());
        if (employee == null || employee.getStatus() != EmployeeStatus.ACTIVE) {
            throw new IllegalArgumentException("재직 중인 직원이 아닙니다.");
        }


        return null;
    }

    private int workMinutes(Shift s){


        if (s.getStartAt() == null
                || s.getEndAt() == null
                || !s.getEndAt().isAfter(s.getStartAt())){
            throw  new IllegalArgumentException("근무시간이 정확하지 않습니다.");
        }
        return 0;
    }
}
