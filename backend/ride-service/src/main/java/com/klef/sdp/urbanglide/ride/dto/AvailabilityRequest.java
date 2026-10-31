package com.klef.sdp.urbanglide.ride.dto;

public class AvailabilityRequest {

    private boolean availability;

    public AvailabilityRequest() {
    }

    public AvailabilityRequest(boolean availability) {
        this.availability = availability;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }
}
