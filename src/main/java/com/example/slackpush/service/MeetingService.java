package com.example.slackpush.service;

import com.example.slackpush.dto.MeetingDto;
import com.example.slackpush.enums.DecisionStatus;
import com.example.slackpush.model.Meeting;
import com.example.slackpush.repository.MeetingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MeetingService {
    private final MeetingRepository meetingRepository;

    public MeetingDto createMeeting(MeetingDto dto){
        Meeting meet=Meeting.builder()
                .status(DecisionStatus.RUNNING)
                .transcript(dto.getTranscript())
                .title(dto.getTitle())
                .build();
        meetingRepository.save(meet);
        return dto;



    }
}
