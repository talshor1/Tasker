package org.example.model.openmeteo;

import java.util.List;

public record OpenMeteoResponse(
        double latitude,
        double longitude,
        Hourly hourly
) {
    public record Hourly(
            List<String> time,
            List<Double> temperature_2m
    ) {}
}
