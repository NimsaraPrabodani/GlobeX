
package com.globemate.globemate.controller;

import java.io.IOException;

import com.globemate.globemate.service.CountryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/api/countries")
    public String getCountries(
            @RequestParam(defaultValue = "Canada") String name)
            throws IOException, InterruptedException {

        return countryService.getCountryInformation(name);
    }
}

