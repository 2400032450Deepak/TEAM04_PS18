package com.klef.sdp.urbanglide.ride.dto;

import java.math.BigDecimal;

public class PaymentRequest {

    private Long rideId;
    private BigDecimal amount;

    public PaymentRequest() {
    }

    public PaymentRequest(Long rideId, BigDecimal amount) {
        this.rideId = rideId;
        this.amount = amount;
    }

    public Long getRideId() {
        return rideId;
    }

    public void setRideId(Long rideId) {
        this.rideId = rideId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
