package com.urbanglide.ride.service;

import com.urbanglide.ride.dto.RideRequest;
import com.urbanglide.ride.dto.RideResponse;

public interface RideService {

    RideResponse createRide(RideRequest request);

    RideResponse getRideById(Long rideId);
}