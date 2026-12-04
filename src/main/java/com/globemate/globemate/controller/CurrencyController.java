package com.globemate.globemate.controller;

import java.io.IOException;
import java.util.Map;

import com.globemate.globemate.currency.CurrencyService;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
//it create API endpoint
@RestController
public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/api/currency/convert")
    public Map<String, Object> convertCurrency(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double amount)
            throws IOException, InterruptedException {

        return currencyService.convertCurrency(from, to, amount);
    }
}

/*from – the original currency.
  to – the target currency.
  amount – the amount to convert.*/