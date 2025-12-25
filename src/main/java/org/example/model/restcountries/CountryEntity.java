package org.example.model.restcountries;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "countries")
public class CountryEntity {

    @Id
    private String cca3;

    private String nameCommon;
    private String nameOfficial;

    private String region;
    private String subregion;

    private Long population;

    @Column(columnDefinition = "text")
    private String rawJson;

    protected CountryEntity() {}

    public CountryEntity(String cca3, String nameCommon, String nameOfficial,
                         String region, String subregion, Long population, String rawJson) {
        this.cca3 = cca3;
        this.nameCommon = nameCommon;
        this.nameOfficial = nameOfficial;
        this.region = region;
        this.subregion = subregion;
        this.population = population;
        this.rawJson = rawJson;
    }
}