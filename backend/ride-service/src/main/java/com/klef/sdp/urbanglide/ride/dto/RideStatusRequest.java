package com.klef.sdp.urbanglide.ride.dto;

import jakarta.validation.constraints.NotBlank;

public class RideStatusRequest {

    @NotBlank
    private String status;

    public RideStatusRequest() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
