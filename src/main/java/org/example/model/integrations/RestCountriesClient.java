package org.example.model.integrations;


import org.example.filters.RateLimiter;
import org.example.model.restcountries.CountryDto;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class RestCountriesClient {

    private final WebClient webClient;

    public RestCountriesClient(ExchangeFilterFunction limiter) {
        this.webClient = WebClient.builder()
                .baseUrl("https://restcountries.com")
                .filter(limiter)
                .build();
    }

    public CountryDto[] fetchAll() {
        return webClient.get()
                .uri(uri -> uri.path("/v3.1/all")
                        .queryParam("fields", "cca3,name,capital,region,subregion,population,languages,currencies")
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::isError, resp ->
                        resp.bodyToMono(String.class)
                                .defaultIfEmpty("")
                                .flatMap(body -> Mono.error(
                                        new RuntimeException("RestCountries error " + resp.statusCode() + " body=" + body)
                                )))
                .bodyToMono(CountryDto[].class)
                .block();
    }
}