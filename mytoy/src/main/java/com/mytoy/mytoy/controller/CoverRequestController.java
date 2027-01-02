package com.mytoy.mytoy.controller;


import com.mytoy.mytoy.dto.CoverRequest;
import com.mytoy.mytoy.service.CoverRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CoverRequestController {


    private final CoverRequestService coverRequestService;


    public CoverRequestController(CoverRequestService coverRequestService){
        this.coverRequestService = coverRequestService;

    }
    @PostMapping("/cover-requests")
    public CoverRequest addCoverRequest(@RequestBody CoverRequest coverRequest){
        coverRequest = coverRequestService.addCoverRequest(coverRequest);
        return coverRequest;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> badRequest(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> conflict(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }

}
