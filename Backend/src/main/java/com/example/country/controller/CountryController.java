package com.example.country.controller;
import java.util.*;

import org.springframework.beans.factory.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.country.service.CountryService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/countries")
public class CountryController {

    @Autowired
    private CountryService countryService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getCountries(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String code,
            @RequestParam(required = false) String continent
    ) {
        return ResponseEntity.ok(
                countryService.getCountries(name, code, continent)
        );
    }
}

