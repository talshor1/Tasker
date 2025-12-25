package org.example.services.taskcreator;

import org.example.model.task.Task;
import org.example.model.task.TaskMapper;
import org.example.model.task.TaskType;
import org.example.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class RestCountriesTaskCreator {

    private final TaskRepository taskRepository;

    public RestCountriesTaskCreator(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void createSyncAllTask(long runDelaySeconds) {
        Task task = new Task(TaskType.RESTCOUNTRIES_SYNC_ALL, "{}", 5);
        taskRepository.save(TaskMapper.toEntity(task));
        System.out.println("Created RestCountries task id=" + task.getId());
    }
}
