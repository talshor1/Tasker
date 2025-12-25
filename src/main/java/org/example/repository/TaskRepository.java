package org.example.repository;

import org.example.model.task.TaskEntity;
import org.example.model.task.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<TaskEntity, UUID> {
    Optional<TaskEntity> findFirstByStatusInAndNextRunAtLessThanEqualOrderByNextRunAtAsc(
            Collection<TaskStatus> statuses,
            Instant now
    );
}
