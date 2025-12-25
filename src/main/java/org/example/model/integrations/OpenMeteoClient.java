package org.example.model.integrations;

import org.example.model.openmeteo.OpenMeteoResponse;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class OpenMeteoClient {

    private final WebClient webClient;

    public OpenMeteoClient(ExchangeFilterFunction limiter) {
        this.webClient = WebClient.builder()
                .baseUrl("https://archive-api.open-meteo.com")
                .filter(limiter)
                .build();
    }

    public OpenMeteoResponse fetchHourlyTemperature(
            double lat,
            double lon,
            String startDate, // yyyy-MM-dd
            String endDate    // yyyy-MM-dd
    ) {
        return webClient.get()
                .uri(uri -> uri.path("/v1/archive")
                        .queryParam("latitude", lat)
                        .queryParam("longitude", lon)
                        .queryParam("start_date", startDate)
                        .queryParam("end_date", endDate)
                        .queryParam("hourly", "temperature_2m")
                        .queryParam("timezone", "GMT")        // see note below
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::isError, resp ->
                        resp.bodyToMono(String.class)
                                .defaultIfEmpty("")
                                .flatMap(body -> Mono.error(
                                        new RuntimeException("Open-Meteo error " + resp.statusCode() + " body=" + body)
                                )))
                .bodyToMono(OpenMeteoResponse.class)
                .block();
    }
}
