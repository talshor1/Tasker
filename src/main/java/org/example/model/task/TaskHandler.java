package org.example.model.task;

public interface TaskHandler {
    TaskType supports();
    void run(Task task) throws Exception;
}
