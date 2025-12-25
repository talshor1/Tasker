package org.example.model.restcountries;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CountryDto(
        String cca3,
        Name name,
        List<String> capital,
        String region,
        String subregion,
        Long population,
        Map<String, String> languages,
        Map<String, Currency> currencies
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Name(String common, String official) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Currency(String name, String symbol) {}
}