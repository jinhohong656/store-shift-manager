package com.mytoy.mytoy.service;


import com.mytoy.mytoy.dto.Employee;
import com.mytoy.mytoy.dto.Shift;
import com.mytoy.mytoy.dto.emum.EmployeeStatus;
import com.mytoy.mytoy.mapper.EmployeeMapper;
import com.mytoy.mytoy.mapper.ShiftMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

@Service
public class ShiftService {

    private static final int MAX_WEEKLY_HOURS = 52;

    private final ShiftMapper shiftMapper;
    private final EmployeeMapper employeeMapper;
    private static final DayOfWeek WEEK_START = DayOfWeek.SUNDAY;

    public ShiftService(ShiftMapper shiftMapper, EmployeeMapper employeeMapper) {
        this.shiftMapper = shiftMapper;
        this.employeeMapper = employeeMapper;
    }

    @Transactional
    public Shift addShift(Shift shift){

        int newMinutes = this.workMinutes(shift);

        //직원 잠금(동기)
        Employee employee = employeeMapper.findByIdForUpdate(shift.getEmployeeId());
        if (employee == null || employee.getStatus() != EmployeeStatus.ACTIVE) {
            throw new IllegalArgumentException("재직 중인 직원이 아닙니다.");
        }

        // 2. 겹치는 근무 확인(동일한 날짜에 중복 근무인지)
        if (shiftMapper.countOverlap(employee.getId(), shift.getStartAt(), shift.getEndAt()) > 0) {
            throw new IllegalStateException("이미 같은 시간에 근무가 있습니다.");
        }

        // 3. 그 근무가 속한 주의 합계 분
        LocalDateTime from = shift.getStartAt().toLocalDate().with(TemporalAdjusters.previous(WEEK_START)).atStartOfDay();
        int total = shiftMapper.sumMinutes(employee.getId(), from, from.plusWeeks(1)) + newMinutes;


        //4. 연장 가능할경우 법적 52시간 아닐경우 계약할때 최대 시간
        int limitHours = employee.isOvertimeAllowed() ? MAX_WEEKLY_HOURS : employee.getWeeklyHours();
        if (total > limitHours * 60) {
            throw new IllegalStateException("주 " + limitHours + "시간을 초과합니다.");
        }

        shiftMapper.insert(shift);

        return shift;
    }

    private int workMinutes(Shift s){


        if (s.getStartAt() == null
                || s.getEndAt() == null
                || !s.getEndAt().isAfter(s.getStartAt())){
            throw  new IllegalArgumentException("근무시간이 정확하지 않습니다.");
        }

        long minutes = Duration.between(s.getStartAt(), s.getEndAt()).toMinutes();
        LocalDateTime bs = s.getBreakStartAt();
        LocalDateTime be = s.getBreakEndAt();
        if (bs == null && be == null) { //휴계시간이 없을경우 둘다 없을 경우
            return (int)minutes;
        }

        if (bs == null || be == null || !be.isAfter(bs)//둘다 없는건
                || bs.isBefore(s.getStartAt()) || be.isAfter(s.getEndAt())) {
            throw new IllegalArgumentException("휴게 시간이 올바르지 않습니다.");
        }

        return (int)(minutes - Duration.between(bs, be).toMinutes());
    }
}
