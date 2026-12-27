package com.mytoy.mytoy.dto;

import com.mytoy.mytoy.dto.emum.EmployeeStatus;

import java.time.LocalDate;

public class    Employee {

    private Long id;                    // 근무자 고유 id
    private String name;                // 이름
    private Integer jobId;              // 직급 (0 단기 파트타이머 ~ 6 스토어 매니저)
    private Integer teamId;             // 소속 팀
    private boolean overtimeAllowed;    // 연장 가능 여부
    private Integer weeklyHours;        // 주 계약 시간 (10, 20, 30, 40)
    private LocalDate hireDate;
    private EmployeeStatus status;      // 재직 상태
    private String phone;               // 연락처


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getJobId() {
        return jobId;
    }

    public void setJobId(Integer jobId) {
        this.jobId = jobId;
    }

    public Integer getTeamId() {
        return teamId;
    }

    public void setTeamId(Integer teamId) {
        this.teamId = teamId;
    }

    public boolean isOvertimeAllowed() {
        return overtimeAllowed;
    }

    public void setOvertimeAllowed(boolean overtimeAllowed) {
        this.overtimeAllowed = overtimeAllowed;
    }

    public Integer getWeeklyHours() {
        return weeklyHours;
    }

    public void setWeeklyHours(Integer weeklyHours) {
        this.weeklyHours = weeklyHours;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public void setStatus(EmployeeStatus status) {
        this.status = status;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}