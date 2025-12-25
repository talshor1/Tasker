package org.example.repository;

import org.example.model.restcountries.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CountryRepository extends JpaRepository<CountryEntity, String> {
    Optional<CountryEntity> findFirstByNameCommonIgnoreCase(String nameCommon);
}