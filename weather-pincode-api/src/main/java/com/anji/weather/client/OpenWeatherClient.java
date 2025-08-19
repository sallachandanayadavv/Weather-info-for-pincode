package com.anji.weather.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OpenWeatherClient {

    private final RestTemplate restTemplate;
    private final String apiKey;

    public OpenWeatherClient(RestTemplate restTemplate, @Value("${openweather.api.key:}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public CurrentWeather fetchCurrent(double lat, double lon) {
        String url = String.format("https://api.openweathermap.org/data/2.5/weather?lat=%s&lon=%s&appid=%s&units=metric",
                lat, lon, apiKey);
        return restTemplate.getForObject(url, CurrentWeather.class);
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CurrentWeather {
        @JsonProperty("main") public Main main;
        @JsonProperty("weather") public java.util.List<Weather> weather;
        @JsonProperty("dt") public long dt;
        @JsonProperty("name") public String name;

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Main {
            @JsonProperty("temp") public Double temp;
        }
        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Weather {
            @JsonProperty("description") public String description;
        }
    }
}
