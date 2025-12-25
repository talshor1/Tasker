package org.example.services.taskcreator;

import org.example.model.task.Task;
import org.example.model.task.TaskEntity;
import org.example.model.task.TaskMapper;
import org.example.model.task.TaskType;
import org.example.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class OpenMeteoTaskCreator {

    private final TaskRepository taskRepository;

    public OpenMeteoTaskCreator(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void createOpenMeteoHourlyTask(double lat, double lon, long runDelaySeconds) {
        String paramsJson = """
                {
                  "latitude": %s,
                  "longitude": %s
                }
                """.formatted(lat, lon);

        Task task = new Task(TaskType.OPEN_METEO_HISTORICAL_HOURLY, paramsJson, runDelaySeconds);
        TaskEntity entity = TaskMapper.toEntity(task);
        taskRepository.save(entity);

        System.out.println("Open-Meteo task created. id=" + task.getId());
    }
}
