package com.urbanglide.ride.service;

import com.urbanglide.ride.dto.RideRequest;
import com.urbanglide.ride.dto.RideResponse;
import com.urbanglide.ride.dto.RideStatusRequest;
import com.urbanglide.ride.entity.Ride;
import com.urbanglide.ride.repository.RideRepository;
import org.springframework.stereotype.Service;

@Service
public class RideServiceImpl implements RideService {

    private final RideRepository rideRepository;

    public RideServiceImpl(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    @Override
    public RideResponse createRide(RideRequest request) {

        Ride ride = new Ride();

        ride.setUserId(request.getUserId());
        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropLocation(request.getDropLocation());
        ride.setStatus("REQUESTED");

        Ride savedRide = rideRepository.save(ride);

        return mapToResponse(savedRide);
    }

    @Override
    public RideResponse getRideById(Long rideId) {

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() ->
                        new RuntimeException("Ride not found with id: " + rideId));

        return mapToResponse(ride);
    }

    private RideResponse mapToResponse(Ride ride) {

        RideResponse response = new RideResponse();

        response.setRideId(ride.getRideId());
        response.setUserId(ride.getUserId());
        response.setDriverId(ride.getDriverId());
        response.setPickupLocation(ride.getPickupLocation());
        response.setDropLocation(ride.getDropLocation());
        response.setStatus(ride.getStatus());

        return response;
    }
    
    @Override
    public RideResponse updateRideStatus(Long rideId, RideStatusRequest request) {

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() ->
                        new RuntimeException("Ride not found with id: " + rideId));

        ride.setStatus(request.getStatus());

        Ride updatedRide = rideRepository.save(ride);

        return mapToResponse(updatedRide);
    }

    @Override
    public RideResponse cancelRide(Long rideId) {

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() ->
                        new RuntimeException("Ride not found with id: " + rideId));

        ride.setStatus("CANCELLED");

        Ride cancelledRide = rideRepository.save(ride);

        return mapToResponse(cancelledRide);
    }
}