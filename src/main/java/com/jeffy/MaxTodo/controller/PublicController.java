package com.jeffy.MaxTodo.controller;

import com.jeffy.MaxTodo.dto.response.SucessComptedResponse;
import com.jeffy.MaxTodo.dto.response.UserCountResponse;
import com.jeffy.MaxTodo.service.PublicService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    private final PublicService publicService;

    public PublicController(PublicService publicService) {
        this.publicService = publicService;
    }

    @GetMapping("/total")
    public ResponseEntity<UserCountResponse> getTotalUsers() {
        UserCountResponse response = new UserCountResponse(publicService.countUsers());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/sucess")
    public ResponseEntity<SucessComptedResponse> getSucessRate(){
        return ResponseEntity.ok(publicService.getSucessRate());
    }
}
