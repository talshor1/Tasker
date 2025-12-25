package org.example.services;


import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaskTickScheduler {

    private final TaskRunner runner;

    public TaskTickScheduler(TaskRunner runner) {
        this.runner = runner;
    }

    @Scheduled(fixedDelay = 1000)
    public void tick() {
        System.out.println("Running task...");
        runner.runOneDueTask();
    }
}