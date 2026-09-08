package com.example.slackpush.dto;

public record TaskProgressDto(
    String taskId,
    String meetingId,
    String phase,
    String status,
    int progressPercent,
    String message
) {
}
