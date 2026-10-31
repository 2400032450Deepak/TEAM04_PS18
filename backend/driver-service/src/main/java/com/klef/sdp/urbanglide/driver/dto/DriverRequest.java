package com.klef.sdp.urbanglide.driver.dto;

import jakarta.validation.constraints.NotBlank;

public class DriverRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String vehicleDetails;

    private boolean availability = true;

    private Double latitude;

    private Double longitude;

    public DriverRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVehicleDetails() {
        return vehicleDetails;
    }

    public void setVehicleDetails(String vehicleDetails) {
        this.vehicleDetails = vehicleDetails;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
}
