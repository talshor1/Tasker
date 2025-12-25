package org.example.repository;

import org.example.model.openmeteo.WeatherHourEntity;
import org.example.model.openmeteo.WeatherHourId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherHourRepository extends JpaRepository<WeatherHourEntity, WeatherHourId> {}
