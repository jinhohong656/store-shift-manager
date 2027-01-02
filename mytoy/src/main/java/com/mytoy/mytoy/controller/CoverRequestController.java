package com.mytoy.mytoy.controller;


import com.mytoy.mytoy.dto.CoverRequest;
import com.mytoy.mytoy.service.CoverRequestService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CoverRequestController {


    private final CoverRequestService coverRequestService;


    public CoverRequestController(CoverRequestService coverRequestService){
        this.coverRequestService = coverRequestService;

    }

    public CoverRequest addCoverRequest(CoverRequest coverRequest){


        coverRequest = coverRequestService.addCoverRequest(coverRequest);


        return null;
    }


}
