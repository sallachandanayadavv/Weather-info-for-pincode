package com.anji.weather.dto;

import java.time.LocalDate;

public class WeatherRequest {
    private String pincode;
    private LocalDate forDate;

    public WeatherRequest() {}

    public WeatherRequest(String pincode, LocalDate forDate) {
        this.pincode = pincode;
        this.forDate = forDate;
    }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public LocalDate getForDate() { return forDate; }
    public void setForDate(LocalDate forDate) { this.forDate = forDate; }
}
