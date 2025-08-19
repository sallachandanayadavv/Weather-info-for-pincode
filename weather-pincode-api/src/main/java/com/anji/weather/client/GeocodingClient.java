package com.anji.weather.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.anji.weather.entity.PincodeLocation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class GeocodingClient {

    private final RestTemplate restTemplate;
    private final String apiKey;

    public GeocodingClient(RestTemplate restTemplate, @Value("${openweather.api.key:}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public PincodeLocation resolvePincode(String pincode) {
        // Using OpenWeather Geocoding API (ZIP endpoint). Country assumed IN by default.
        String url = String.format("https://api.openweathermap.org/geo/1.0/zip?zip=%s,IN&appid=%s", pincode, apiKey);
        GeoZipResponse resp = restTemplate.getForObject(url, GeoZipResponse.class);
        if (resp == null) throw new RuntimeException("Empty geocoding response");
        return new PincodeLocation(pincode, resp.lat, resp.lon);
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GeoZipResponse {
        @JsonProperty("lat") public double lat;
        @JsonProperty("lon") public double lon;
        @JsonProperty("name") public String name;
    }
}
