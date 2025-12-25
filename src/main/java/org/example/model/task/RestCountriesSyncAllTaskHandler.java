package org.example.model.task;


import org.example.model.integrations.RestCountriesClient;
import org.example.model.restcountries.CountryDto;
import org.example.model.restcountries.CountryEntity;
import org.example.repository.CountryRepository;
import org.example.util.JsonUtil;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;

@Component
public class RestCountriesSyncAllTaskHandler implements TaskHandler {

    private final RestCountriesClient client;
    private final CountryRepository repo;

    public RestCountriesSyncAllTaskHandler(RestCountriesClient client, CountryRepository repo) {
        this.client = client;
        this.repo = repo;
    }

    @Override
    public TaskType supports() {
        return TaskType.RESTCOUNTRIES_SYNC_ALL;
    }

    @Override
    @Transactional
    public void run(Task task) {
        task.setStatus(TaskStatus.RUNNING);
        task.setLastRunAt(Instant.now());
        task.setLastError(null);

        CountryDto[] countries = client.fetchAll();
        if (countries == null) throw new RuntimeException("RestCountries response is null");

        repo.saveAll(Arrays.stream(countries)
                .filter(c -> c.cca3() != null && c.name() != null)
                .map(c -> new CountryEntity(
                        c.cca3(),
                        c.name().common(),
                        c.name().official(),
                        c.region(),
                        c.subregion(),
                        c.population(),
                        JsonUtil.toJson(c) // keep raw
                ))
                .toList());

        task.setStatus(TaskStatus.SUCCESS);
        task.setAttempt(0);
        task.setNextRunAt(Instant.now().plus(task.getRunDelay(), ChronoUnit.SECONDS));

        task.setCursorJson(null);
    }
}
