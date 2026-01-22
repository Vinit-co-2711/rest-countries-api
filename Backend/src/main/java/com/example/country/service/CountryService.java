package com.example.country.service;
import java.util.*;

import org.springframework.stereotype.*;
import org.springframework.web.client.RestTemplate;


@Service
public class CountryService {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String API_URL =
            "https://api.first.org/data/v1/countries";

    public Map<String, Object> getCountries(
            String name,
            String code,
            String continent
    ) {

        Map<String, Object> response = restTemplate.getForObject(API_URL, Map.class);

        Map<String, Map<String, String>> countries =
                (Map<String, Map<String, String>>) response.get("data");

        List<Map<String, String>> filteredCountries = new ArrayList<>();

        for (Map.Entry<String, Map<String, String>> entry : countries.entrySet()) {

            String countryCode = entry.getKey();
            Map<String, String> country = entry.getValue();

            boolean matches = true;

            if (name != null &&
                !country.get("country").toLowerCase()
                        .contains(name.toLowerCase())) {
                matches = false;
            }

            if (code != null &&
                !countryCode.equalsIgnoreCase(code)) {
                matches = false;
            }

            if (continent != null &&
                !country.get("region").equalsIgnoreCase(continent)) {
                matches = false;
            }

            if (matches) {
                Map<String, String> result = new HashMap<>();
                result.put("code", countryCode);
                result.put("name", country.get("country"));
                result.put("continent", country.get("region"));
                filteredCountries.add(result);
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("count", filteredCountries.size());
        result.put("countries", filteredCountries);

        return result;
    }
}
