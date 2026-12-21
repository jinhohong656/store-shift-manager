package com.mytoy.mytoy.dto;

import java.time.LocalDateTime;

public class shift {


    private Long id;                     // 근무 번호
    private Long employeeId;             // 누가
    private Long zoneId;                 // 어느 구역에서
    private LocalDateTime startAt;       // 근무 시작
    private LocalDateTime endAt;         // 근무 종료
    private LocalDateTime breakStartAt;  // 휴게 시작
    private LocalDateTime breakEndAt;    // 휴게 종료

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getZoneId() {
        return zoneId;
    }

    public void setZoneId(Long zoneId) {
        this.zoneId = zoneId;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public void setStartAt(LocalDateTime startAt) {
        this.startAt = startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }

    public void setEndAt(LocalDateTime endAt) {
        this.endAt = endAt;
    }

    public LocalDateTime getBreakStartAt() {
        return breakStartAt;
    }

    public void setBreakStartAt(LocalDateTime breakStartAt) {
        this.breakStartAt = breakStartAt;
    }

    public LocalDateTime getBreakEndAt() {
        return breakEndAt;
    }

    public void setBreakEndAt(LocalDateTime breakEndAt) {
        this.breakEndAt = breakEndAt;
    }
}
