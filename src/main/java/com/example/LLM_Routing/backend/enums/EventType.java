package com.example.LLM_Routing.backend.enums;

public enum EventType {

    ACTION_EXECUTION_REQUESTED,

    EXECUTE_SAGA_STEP,

    RETRY_SAGA_STEP,

    COMPENSATE_SAGA
}