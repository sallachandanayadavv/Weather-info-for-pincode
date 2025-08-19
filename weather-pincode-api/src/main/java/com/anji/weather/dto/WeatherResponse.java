package com.anji.weather.dto;

import java.time.LocalDate;

public class WeatherResponse {
    private String pincode;
    private double latitude;
    private double longitude;
    private LocalDate forDate;
    private Double temperatureCelsius;
    private String description;
    private String source;

    public WeatherResponse() {}

    public WeatherResponse(String pincode, double latitude, double longitude, LocalDate forDate,
                           Double temperatureCelsius, String description, String source) {
        this.pincode = pincode;
        this.latitude = latitude;
        this.longitude = longitude;
        this.forDate = forDate;
        this.temperatureCelsius = temperatureCelsius;
        this.description = description;
        this.source = source;
    }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public LocalDate getForDate() { return forDate; }
    public void setForDate(LocalDate forDate) { this.forDate = forDate; }
    public Double getTemperatureCelsius() { return temperatureCelsius; }
    public void setTemperatureCelsius(Double temperatureCelsius) { this.temperatureCelsius = temperatureCelsius; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}
