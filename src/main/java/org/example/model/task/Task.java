package org.example.model.task;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class Task {

    private UUID id;

    private TaskType type;

    private TaskStatus status;

    /**
     * Task configuration
     * Example: {"perPage":6,"pageStart":1}
     */
    private String paramsJson;

    /**
     * Mutable execution state
     * Example: {"nextPage":2,"totalPages":4}
     */
    private String cursorJson;

    private int attempt;

    private Instant nextRunAt;

    private Instant lastRunAt;

    private String lastError;

    private long runDelay;

    private Instant createdAt;

    private Instant updatedAt;

    public Task(TaskType type, String paramsJson, long runDelay) {
        this.id = UUID.randomUUID();
        this.type = type;
        this.paramsJson = paramsJson;
        this.status = TaskStatus.PENDING;
        this.attempt = 0;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
        this.nextRunAt = this.createdAt;
        this.runDelay = runDelay;
    }
}
