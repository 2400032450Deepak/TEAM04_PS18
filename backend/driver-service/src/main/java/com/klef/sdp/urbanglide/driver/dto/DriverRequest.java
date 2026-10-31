package com.klef.sdp.urbanglide.driver.dto;

import jakarta.validation.constraints.NotBlank;

public class DriverRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String vehicleDetails;

    private boolean availability = true;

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
}
