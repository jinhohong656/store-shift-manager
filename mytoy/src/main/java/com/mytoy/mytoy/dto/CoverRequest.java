package com.mytoy.mytoy.dto;

import com.mytoy.mytoy.dto.emum.CoverRequestStatus;

import java.time.LocalDateTime;

public class CoverRequest {

    private Long id;                    //coverRequest 고유 pk
    private Long shiftId;               //shit pk
    private Long requesterId;           //근무 요청한 근무자 pk
    private Long accepterId;            //근무 수락한 근무자 pk
    private CoverRequestStatus status;  //근무 현재 상태값
    private LocalDateTime createdAt;    //근무 대타요청 시간
    private LocalDateTime acceptedAt;   //근무 대타 수락 시간

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getShiftId() {
        return shiftId;
    }

    public void setShiftId(Long shiftId) {
        this.shiftId = shiftId;
    }

    public Long getRequesterId() {
        return requesterId;
    }

    public void setRequesterId(Long requesterId) {
        this.requesterId = requesterId;
    }

    public Long getAccepterId() {
        return accepterId;
    }

    public void setAccepterId(Long accepterId) {
        this.accepterId = accepterId;
    }

    public CoverRequestStatus getStatus() {
        return status;
    }

    public void setStatus(CoverRequestStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getAcceptedAt() {
        return acceptedAt;
    }

    public void setAcceptedAt(LocalDateTime acceptedAt) {
        this.acceptedAt = acceptedAt;
    }
}
