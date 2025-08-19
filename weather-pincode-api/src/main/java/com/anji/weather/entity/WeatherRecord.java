package com.anji.weather.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "weather_record",
       uniqueConstraints = @UniqueConstraint(columnNames = {"pincode", "for_date"}))
public class WeatherRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String pincode;

    @Column(name = "for_date", nullable = false)
    private LocalDate forDate;

    private Double temperatureCelsius;
    private String description;

    @Lob
    private String rawJson;

    public WeatherRecord() {}

    public WeatherRecord(String pincode, LocalDate forDate, Double temperatureCelsius, String description, String rawJson) {
        this.pincode = pincode;
        this.forDate = forDate;
        this.temperatureCelsius = temperatureCelsius;
        this.description = description;
        this.rawJson = rawJson;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public LocalDate getForDate() { return forDate; }
    public void setForDate(LocalDate forDate) { this.forDate = forDate; }
    public Double getTemperatureCelsius() { return temperatureCelsius; }
    public void setTemperatureCelsius(Double temperatureCelsius) { this.temperatureCelsius = temperatureCelsius; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getRawJson() { return rawJson; }
    public void setRawJson(String rawJson) { this.rawJson = rawJson; }
}
