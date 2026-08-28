package com.example.LLM_Routing.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import com.example.LLM_Routing.backend.enums.ActionDestinationStatus;
import com.example.LLM_Routing.backend.enums.ActionDestinationType;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "action_destinations")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActionDestination {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "action_item_id", nullable = false)
    private UUID actionItemId;

    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    private ActionDestinationType type;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ActionDestinationStatus status = ActionDestinationStatus.PENDING;

    @Column(name = "external_id")
    private String externalId;

    @Column(name = "attempt_count", nullable = false)
    @Builder.Default
    private int attemptCount = 0;

    @Size(max = 1000)
    @Column(name = "last_error")
    private String lastError;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}