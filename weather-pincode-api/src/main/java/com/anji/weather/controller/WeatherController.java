package com.anji.weather.controller;

import com.anji.weather.dto.WeatherRequest;
import com.anji.weather.dto.WeatherResponse;
import com.anji.weather.service.WeatherService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    // Option A: POST with JSON body
    @PostMapping("/weather")
    public ResponseEntity<WeatherResponse> getWeather(@RequestBody WeatherRequest request) {
        return ResponseEntity.ok(weatherService.getWeather(request));
    }

    // Option B: GET with query params (easier in Postman)
    @GetMapping("/weather")
    public ResponseEntity<WeatherResponse> getWeather(
            @RequestParam String pincode,
            @RequestParam("for_date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate forDate) {
        WeatherRequest req = new WeatherRequest(pincode, forDate);
        return ResponseEntity.ok(weatherService.getWeather(req));
    }
}
