package com.klef.sdp.urbanglide.ride.service;

import com.klef.sdp.urbanglide.ride.dto.RideRequest;
import com.klef.sdp.urbanglide.ride.dto.RideResponse;
import com.klef.sdp.urbanglide.ride.dto.RideStatusRequest;

import java.math.BigDecimal;

public interface RideService {

    RideResponse createRide(RideRequest request);

    RideResponse getRideById(Long rideId);

    RideResponse updateRideStatus(Long rideId, RideStatusRequest request);

    RideResponse cancelRide(Long rideId);

    RideResponse assignDriver(Long rideId);

    RideResponse completeRide(Long rideId, BigDecimal fareAmount);
}
