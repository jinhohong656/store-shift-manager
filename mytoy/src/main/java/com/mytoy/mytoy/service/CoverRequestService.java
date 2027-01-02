package com.mytoy.mytoy.service;


import com.mytoy.mytoy.dto.CoverRequest;
import com.mytoy.mytoy.dto.Shift;
import com.mytoy.mytoy.mapper.CoverRequestMapper;
import com.mytoy.mytoy.mapper.ShiftMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class CoverRequestService {

    private final CoverRequestMapper coverRequestMapper;
    private final ShiftMapper shiftMapper;

    public CoverRequestService(CoverRequestMapper coverRequestMapper, ShiftMapper shiftMapper){
        this.coverRequestMapper = coverRequestMapper;
        this.shiftMapper = shiftMapper;
    }
    @Transactional
    public CoverRequest addCoverRequest(CoverRequest coverRequest){

        Shift shift = shiftMapper.findByIdForUpdate(coverRequest.getShiftId());

        if (shift == null){
            throw new IllegalArgumentException("없는 근무입니다.");
        }

        if (!shift.getEmployeeId().equals(coverRequest.getRequesterId())){
            throw new IllegalArgumentException("본인 근무가 아닙니다.");
        }

        /*
        if (coverRequest.getRequesterId().equals(coverRequest.getAccepterId())){
            throw new IllegalStateException("본인 근무입니다.");
         }
         */

        if (!shift.getStartAt().isAfter(LocalDateTime.now())){
            throw new IllegalStateException("이미 시작된 근무입니다.");
        }


        return null;
    }
}
