package org.example.model.task;

public class TaskMapper {

    public static TaskEntity toEntity(Task task) {
        TaskEntity e = new TaskEntity();
        e.setId(task.getId());
        e.setType(task.getType());
        e.setStatus(task.getStatus());
        e.setParamsJson(task.getParamsJson());
        e.setCursorJson(task.getCursorJson());
        e.setAttempt(task.getAttempt());
        e.setNextRunAt(task.getNextRunAt());
        e.setLastRunAt(task.getLastRunAt());
        e.setLastError(task.getLastError());
        e.setCreatedAt(task.getCreatedAt());
        e.setUpdatedAt(task.getUpdatedAt());
        e.setRunDelay(task.getRunDelay());
        return e;
    }

    public static Task toDomain(TaskEntity e) {
        Task t = new Task(e.getType(), e.getParamsJson(), e.getRunDelay());
        t.setId(e.getId());
        t.setStatus(e.getStatus());
        t.setCursorJson(e.getCursorJson());
        t.setAttempt(e.getAttempt());
        t.setNextRunAt(e.getNextRunAt());
        t.setLastRunAt(e.getLastRunAt());
        t.setLastError(e.getLastError());
        t.setCreatedAt(e.getCreatedAt());
        t.setUpdatedAt(e.getUpdatedAt());
        return t;
    }
}
