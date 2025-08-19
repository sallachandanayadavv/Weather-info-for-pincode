package com.anji.weather.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pincode_location")
public class PincodeLocation {
    @Id
    private String pincode;

    private double latitude;
    private double longitude;

    public PincodeLocation() {}

    public PincodeLocation(String pincode, double latitude, double longitude) {
        this.pincode = pincode;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
