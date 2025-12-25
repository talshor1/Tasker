package org.example.model.task;


import org.example.model.integrations.OpenMeteoClient;
import org.example.model.openmeteo.*;
import org.example.repository.WeatherHourRepository;
import org.example.util.JsonUtil;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Component
public class OpenMeteoHistoricalTaskHandler implements TaskHandler {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ISO_LOCAL_DATE;

    private final OpenMeteoClient client;
    private final WeatherHourRepository repo;

    public OpenMeteoHistoricalTaskHandler(OpenMeteoClient client, WeatherHourRepository repo) {
        this.client = client;
        this.repo = repo;
    }

    @Override
    public TaskType supports() {
        return TaskType.OPEN_METEO_HISTORICAL_HOURLY;
    }

    @Override
    @Transactional
    public void run(Task task) {
        OpenMeteoParams params = JsonUtil.fromJson(task.getParamsJson(), OpenMeteoParams.class);

        LocalDate today = LocalDate.now(ZoneId.systemDefault());
        LocalDate lastCompleteDay = today.minusDays(5);

        OpenMeteoCursor cursor = (task.getCursorJson() == null || task.getCursorJson().isBlank())
                ? new OpenMeteoCursor(lastCompleteDay.format(DATE))
                : JsonUtil.fromJson(task.getCursorJson(), OpenMeteoCursor.class);

        LocalDate day = LocalDate.parse(cursor.nextDate(), DATE);

        task.setStatus(TaskStatus.RUNNING);
        task.setLastRunAt(Instant.now());
        task.setLastError(null);

        if (day.isAfter(lastCompleteDay)) {
            task.setStatus(TaskStatus.SUCCESS);
            task.setNextRunAt(Instant.now().plus(task.getRunDelay(), ChronoUnit.SECONDS));
            task.setCursorJson(JsonUtil.toJson(new OpenMeteoCursor(lastCompleteDay.format(DATE))));
            task.setAttempt(0);
            return;
        }

        String dateStr = day.format(DATE);

        OpenMeteoResponse resp = client.fetchHourlyTemperature(
                params.latitude(),
                params.longitude(),
                dateStr,
                dateStr
        );
        if (resp == null || resp.hourly() == null) {
            throw new RuntimeException("Open-Meteo response missing hourly data");
        }

        List<String> times = resp.hourly().time();
        List<Double> temps = resp.hourly().temperature_2m();
        if (times == null || temps == null || times.size() != temps.size()) {
            throw new RuntimeException("Open-Meteo hourly arrays invalid");
        }

        List<WeatherHourEntity> batch = new ArrayList<>(times.size());
        for (int i = 0; i < times.size(); i++) {
            Instant ts = LocalDateTime.parse(times.get(i))
                    .toInstant(ZoneOffset.UTC);
            batch.add(new WeatherHourEntity(
                    new WeatherHourId(params.latitude(), params.longitude(), ts),
                    temps.get(i)
            ));
        }
        repo.saveAll(batch);

        LocalDate next = day.plusDays(1);
        task.setCursorJson(JsonUtil.toJson(new OpenMeteoCursor(next.format(DATE))));
        task.setStatus(TaskStatus.PENDING);
        task.setNextRunAt(Instant.now());
    }
}
