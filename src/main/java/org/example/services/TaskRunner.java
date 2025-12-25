package org.example.services;


import org.example.model.task.*;
import org.example.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class TaskRunner {
    TaskStatus[] statusesToFetch = {TaskStatus.PENDING, TaskStatus.SUCCESS};
    private final TaskRepository taskRepository;
    private final List<TaskHandler> handlers;

    public TaskRunner(TaskRepository taskRepository, List<TaskHandler> handlers) {
        this.taskRepository = taskRepository;
        this.handlers = handlers;
    }

    private TaskHandler handlerFor(Task task) {
        return handlers.stream()
                .filter(h -> h.supports() == task.getType())
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No handler for type " + task.getType()));
    }

    @Transactional
    public void runOneDueTask() {
        TaskEntity entity = taskRepository
                .findFirstByStatusInAndNextRunAtLessThanEqualOrderByNextRunAtAsc(List.of(statusesToFetch), Instant.now())
                .orElse(null);

        if (entity == null) {
            System.out.println("No due tasks found");
            return;
        }

        Task task = TaskMapper.toDomain(entity);

        System.out.println("Running task: " + task.getId());

        try {
            handlerFor(task).run(task);
            TaskEntity updated = TaskMapper.toEntity(task);
            taskRepository.save(updated);
        } catch (Exception e) {
            task.setStatus(TaskStatus.FAILED);
            task.setAttempt(task.getAttempt() + 1);
            task.setLastError(e.getMessage());
            task.setNextRunAt(Instant.now().plusSeconds(30));

            TaskEntity updated = TaskMapper.toEntity(task);
            taskRepository.save(updated);

            throw new RuntimeException("Task failed: " + task.getId(), e);
        }
    }
}
