package com.example.slackpush.repository;

import com.example.slackpush.enums.ActionDestinationStatus;
import com.example.slackpush.model.ActionDestination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ActionDestinationRepository extends JpaRepository<ActionDestination, UUID> {

    List<ActionDestination> findByStatus(ActionDestinationStatus status);
}
