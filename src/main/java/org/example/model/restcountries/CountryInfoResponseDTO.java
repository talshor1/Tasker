package org.example.model.restcountries;

public record CountryInfoResponseDTO(
        String nameCommon,
        Long population,
        String region
) {}