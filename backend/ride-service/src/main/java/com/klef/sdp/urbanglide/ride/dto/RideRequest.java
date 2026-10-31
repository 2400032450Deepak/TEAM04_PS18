package com.klef.sdp.urbanglide.ride.dto;

import jakarta.validation.constraints.NotBlank;

public class RideRequest {

    @NotBlank
    private String userId;

    @NotBlank
    private String pickupLocation;

    @NotBlank
    private String dropLocation;

    public RideRequest() {
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(String dropLocation) {
        this.dropLocation = dropLocation;
    }
}
