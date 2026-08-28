package com.example.LLM_Routing.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import com.example.LLM_Routing.backend.enums.ActionItemStatus;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "action_items")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "meeting_id", nullable = false)
    private UUID meetingId;

    @Column(name = "title", nullable = false)
    private String title;

    @Size(max = 10000)
    @Column(name = "description")
    private String description;

    @Column(name = "assignee_name")
    private String assigneeName;

    @Column(name = "assignee_email")
    private String assigneeEmail;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "confidence")
    private Double confidence;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ActionItemStatus status = ActionItemStatus.DETECTED;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}