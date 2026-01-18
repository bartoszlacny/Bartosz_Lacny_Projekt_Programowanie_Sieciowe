package com.example.Projekt_Programowanie_Sieciowe_Bartosz_Lacny.service;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class NbpService {

    private final String NBP_API_URL = "http://api.nbp.pl/api/exchangerates/rates/a/{code}/?format=json";
    private final String NBP_TABLE_URL = "http://api.nbp.pl/api/exchangerates/tables/a/?format=json";
    private final RestTemplate restTemplate = new RestTemplate();

    public Double getExchangeRate(String currencyCode) {
        try {
            NbpResponse response = restTemplate.getForObject(NBP_API_URL, NbpResponse.class, currencyCode);
            return response.rates.get(0).mid;
        } catch (Exception e) {
            return 0.0;
        }
    }

    public List<Map<String, String>> getAvailableCurrencies() {
        try {
            NbpTable[] response = restTemplate.getForObject(NBP_TABLE_URL, NbpTable[].class);

            if (response != null && response.length > 0) {
                return response[0].rates.stream().map(rate -> {
                    Map<String, String> map = new java.util.HashMap<>();
                    map.put("code", rate.code);
                    map.put("name", rate.currency);
                    return map;
                }).collect(Collectors.toList());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class NbpResponse {
        public List<Rate> rates;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class NbpTable {
        public List<Rate> rates;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class Rate {
        public String currency;
        public String code;
        public Double mid;
    }
}
