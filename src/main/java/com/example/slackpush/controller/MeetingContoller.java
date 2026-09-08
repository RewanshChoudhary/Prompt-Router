package com.example.slackpush.controller;

import com.example.slackpush.dto.MeetingDto;
import com.example.slackpush.service.MeetingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/meeting")
@RequiredArgsConstructor

public class MeetingContoller {
    private final MeetingService meetingService;


    public ResponseEntity createMeeting(@Valid @RequestBody MeetingDto meetingDto){
         meetingService.createMeeting(meetingDto);
        return ResponseEntity.ok().body(meetingDto);


    }
}
