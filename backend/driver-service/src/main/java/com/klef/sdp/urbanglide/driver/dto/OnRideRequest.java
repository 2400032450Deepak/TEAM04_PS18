package com.klef.sdp.urbanglide.driver.dto;

public class OnRideRequest {

    private boolean onRide;

    public OnRideRequest() {
    }

    public OnRideRequest(boolean onRide) {
        this.onRide = onRide;
    }

    public boolean isOnRide() {
        return onRide;
    }

    public void setOnRide(boolean onRide) {
        this.onRide = onRide;
    }
}
