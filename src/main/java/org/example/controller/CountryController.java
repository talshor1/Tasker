package org.example.controller;


import org.example.model.restcountries.CountryEntity;
import org.example.model.restcountries.CountryInfoResponseDTO;
import org.example.repository.CountryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/countries")
public class CountryController {

    private final CountryRepository repo;

    public CountryController(CountryRepository repo) {
        this.repo = repo;
    }

    // GET /countries/by-name?name=France
    @GetMapping("/by-name")
    public ResponseEntity<CountryInfoResponseDTO> byName(@RequestParam("name") String name) {
        return repo.findFirstByNameCommonIgnoreCase(name)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private CountryInfoResponseDTO toResponse(CountryEntity e) {
        return new CountryInfoResponseDTO(e.getNameCommon(), e.getPopulation(), e.getRegion());
    }
}
