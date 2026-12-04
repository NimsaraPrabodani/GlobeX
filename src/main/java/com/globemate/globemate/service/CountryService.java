package com.globemate.globemate.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CountryService {

    @Value("${REST_COUNTRIES_API_KEY}")
    private String apiKey;

    private final HttpClient client = HttpClient.newHttpClient();

    public String getCountryInformation(String countryName)
            throws IOException, InterruptedException {

String url =
        "https://api.restcountries.com/countries/v5/names.common/"
        + java.net.URLEncoder.encode(
                countryName,
                java.nio.charset.StandardCharsets.UTF_8
        )
        + "?pretty=1";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + apiKey)
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IllegalStateException(
                    "Country API returned status: " + response.statusCode()
            );
        }

        return response.body();
    }
}