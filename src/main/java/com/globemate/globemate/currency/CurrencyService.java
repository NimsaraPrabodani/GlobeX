
package com.globemate.globemate.currency;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.LinkedHashMap;
import org.springframework.stereotype.Service;

@Service
public class CurrencyService {

    private final HttpClient client = HttpClient.newHttpClient();

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String getExchangeRates(String baseCurrency)
            throws IOException, InterruptedException {

        String url = "https://open.er-api.com/v6/latest/"
                + baseCurrency.toUpperCase();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IllegalStateException(
                    "Currency API returned status: "
                            + response.statusCode()
            );
        }

        return response.body();
    }

    public Map<String, Object> convertCurrency(
            String from,
            String to,
            double amount
    ) throws IOException, InterruptedException {

        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero."
            );
        }

        from = from.toUpperCase();
        to = to.toUpperCase();

        String response = getExchangeRates(from);

        JsonNode root = objectMapper.readTree(response);

        if (!"success".equals(root.path("result").asText())) {
            throw new IllegalStateException(
                    "Unable to retrieve exchange rates."
            );
        }

        JsonNode rateNode = root.path("rates").path(to);

        if (rateNode.isMissingNode() || !rateNode.isNumber()) {
            throw new IllegalArgumentException(
                    "Unsupported target currency: " + to
            );
        }

        double exchangeRate = rateNode.asDouble();
        double convertedAmount = amount * exchangeRate;

        Map<String, Object> result = new LinkedHashMap<>();

result.put("from", from);
result.put("to", to);
result.put("amount", amount);
result.put("exchangeRate", exchangeRate);
result.put("convertedAmount", convertedAmount);
result.put("lastUpdated",
        root.path("time_last_update_utc").asText());

return result;
    }
}
