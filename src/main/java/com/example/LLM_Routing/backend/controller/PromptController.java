package com.example.LLM_Routing.backend.controller;

import com.example.LLM_Routing.backend.dto.ApiResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/prompt")
public class PromptController {
    @PostMapping("/send")
    public ResponseEntity<ApiResponseDto> acceptPrompt(@RequestBody PromptRequest promptRequest){

    }
}
