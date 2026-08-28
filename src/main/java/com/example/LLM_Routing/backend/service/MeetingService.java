package com.example.LLM_Routing.backend.service;

import com.example.LLM_Routing.backend.dto.MeetingDto;
import com.example.LLM_Routing.backend.enums.DecisionStatus;
import com.example.LLM_Routing.backend.model.Meeting;
import com.example.LLM_Routing.backend.repository.MeetingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MeetingService {

    private final MeetingRepository meetingRepository;

    public MeetingDto createMeeting(MeetingDto request){
        Meeting meeting=Meeting.builder()
                .status(DecisionStatus.PENDING)
                .title(request.getTitle())
                .transcript(request.getTranscript())
                .build();

        meetingRepository.save(meeting);


    }
}
