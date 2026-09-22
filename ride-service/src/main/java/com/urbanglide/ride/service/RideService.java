package com.urbanglide.ride.service;

import com.urbanglide.ride.dto.RideRequest;
import com.urbanglide.ride.dto.RideResponse;
import com.urbanglide.ride.dto.RideStatusRequest;

public interface RideService {

    RideResponse createRide(RideRequest request);

    RideResponse getRideById(Long rideId);

    RideResponse updateRideStatus(Long rideId, RideStatusRequest request);
    
    RideResponse cancelRide(Long rideId);
}