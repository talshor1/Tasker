package org.example.model.openmeteo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "weather_hourly")
public class WeatherHourEntity {

    @EmbeddedId
    private WeatherHourId id;

    private Double temperature2m;

    protected WeatherHourEntity() {}

    public WeatherHourEntity(WeatherHourId id, Double temperature2m) {
        this.id = id;
        this.temperature2m = temperature2m;
    }
}