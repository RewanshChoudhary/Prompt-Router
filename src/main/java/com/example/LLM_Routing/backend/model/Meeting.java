package com.example.LLM_Routing.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.repository.Modifying;

import com.example.LLM_Routing.backend.enums.DecisionStatus;
import java.time.LocalDateTime;
import java.util.UUID;


@Data
@Entity(name = "meeting")
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, name = "title")
    private String title;
    @Size(min = 10, max = 10000)
    @Column(name = "transcript", nullable = false)
    private String transcript;

    @Column(name="status",nullable=false)
    @Enumerated(EnumType.STRING)

    private
    DecisionStatus status;


    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;




}
