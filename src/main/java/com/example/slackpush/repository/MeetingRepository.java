package com.example.slackpush.repository;

import com.example.slackpush.enums.DecisionStatus;
import com.example.slackpush.model.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MeetingRepository extends JpaRepository<Meeting, UUID> {
    List<Meeting> findByStatus(DecisionStatus status);
}
