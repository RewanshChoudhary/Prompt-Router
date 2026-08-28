package com.example.slackpush.controller;

import com.example.slackpush.dto.ApiResponseDto;
import com.example.slackpush.dto.MeetingDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/meeting")
@RequiredArgsConstructor
public class MeetingController {
 private final MeetingService meetingService;

    @PostMapping("/meetings")
    private ResponseEntity<ApiResponseDto> creaetMeeting(@Valid  @RequestBody MeetingDto request){


    }



}
