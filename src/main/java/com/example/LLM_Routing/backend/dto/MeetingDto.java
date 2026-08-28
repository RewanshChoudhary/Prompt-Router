package com.example.LLM_Routing.backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class MeetingDto {
    @NotNull
    @Size(min=3,max=300)
    private String title;
    @Size(min=10,max=10000)
    @NotNull
    private String transcript;

}
