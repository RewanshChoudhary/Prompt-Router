-- PostgreSQL schema for Temp-push backend
-- Mirrors the JPA entities in com.example.slackpush.model

-- User table-- Mirrors the JPA entities in com.example.slackpush.model
CREATE TABLE IF NOT EXISTS users (
    id          UUID PRIMARY KEY,
    role        VARCHAR(50),
    password    VARCHAR(255) NOT NULL,
    username    VARCHAR(255),
    blacklisted BOOLEAN DEFAULT FALSE
);

-- Meeting table
CREATE TABLE IF NOT EXISTS meeting (
    id         UUID PRIMARY KEY,
    title      VARCHAR(255) NOT NULL,
    transcript TEXT NOT NULL,
    status     VARCHAR(50) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

-- Action Items table
CREATE TABLE IF NOT EXISTS action_items (
    id             UUID PRIMARY KEY,
    meeting_id     UUID NOT NULL,
    title          VARCHAR(255) NOT NULL,
    description    VARCHAR(10000),
    assignee_name  VARCHAR(255),
    assignee_email VARCHAR(255),
    due_date       TIMESTAMP,
    confidence     DOUBLE PRECISION,
    status         VARCHAR(50) NOT NULL DEFAULT 'DETECTED',
    created_at     TIMESTAMP,
    CONSTRAINT fk_action_items_meeting FOREIGN KEY (meeting_id) REFERENCES meeting (id)
);

-- Action Destinations table
CREATE TABLE IF NOT EXISTS action_destinations (
    id             UUID PRIMARY KEY,
    action_item_id UUID NOT NULL,
    type           VARCHAR(50) NOT NULL,
    status         VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    external_id    VARCHAR(255),
    attempt_count  INTEGER NOT NULL DEFAULT 0,
    last_error     VARCHAR(1000),
    created_at     TIMESTAMP,
    updated_at     TIMESTAMP,
    CONSTRAINT fk_action_destinations_action_item FOREIGN KEY (action_item_id) REFERENCES action_items (id)
);

-- Outbox Events table
CREATE TABLE IF NOT EXISTS outbox_events (
    id              UUID PRIMARY KEY,
    aggregate_id    UUID NOT NULL,
    event_type      VARCHAR(50) NOT NULL DEFAULT 'ACTION_EXECUTION_REQUESTED',
    payload         TEXT NOT NULL,
    status          VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    attempt_count   INTEGER NOT NULL DEFAULT 0,
    next_attempt_at TIMESTAMP,
    created_at      TIMESTAMP,
    processed_at    TIMESTAMP
);
