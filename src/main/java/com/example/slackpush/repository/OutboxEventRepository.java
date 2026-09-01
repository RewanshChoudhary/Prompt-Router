package com.example.slackpush.repository;

import com.example.slackpush.enums.OutboxEventStatus;
import com.example.slackpush.model.OutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface OutboxEventRepository extends JpaRepository<OutboxEvent, UUID> {
    List<OutboxEvent> findByStatus(OutboxEventStatus status);
    List<OutboxEvent> findByStatusAndNextAttemptAtBefore(OutboxEventStatus status, LocalDateTime dateTime);
    List<OutboxEvent> findByAggregateId(UUID aggregateId);
}
