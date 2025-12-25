package org.example.model.openmeteo;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

@Embeddable
public class WeatherHourId implements Serializable {

    private Double latitude;
    private Double longitude;
    private Instant ts; // hour timestamp

    protected WeatherHourId() {}

    public WeatherHourId(Double latitude, Double longitude, Instant ts) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.ts = ts;
    }

    // getters/setters

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WeatherHourId that)) return false;
        return Objects.equals(latitude, that.latitude)
                && Objects.equals(longitude, that.longitude)
                && Objects.equals(ts, that.ts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(latitude, longitude, ts);
    }
}