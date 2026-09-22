package com.urbanglide.ride.controller;

import com.urbanglide.ride.dto.RideRequest;
import com.urbanglide.ride.dto.RideResponse;
import com.urbanglide.ride.dto.RideStatusRequest;
import com.urbanglide.ride.service.RideService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping
    public ResponseEntity<RideResponse> createRide(
            @Valid @RequestBody RideRequest request) {

        RideResponse response = rideService.createRide(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{rideId}")
    public ResponseEntity<RideResponse> getRide(
            @PathVariable Long rideId) {

        return ResponseEntity.ok(rideService.getRideById(rideId));
    }
    
    
    @PutMapping("/{rideId}/status")
    public ResponseEntity<RideResponse> updateRideStatus(
            @PathVariable Long rideId,
            @Valid @RequestBody RideStatusRequest request) {

        return ResponseEntity.ok(
                rideService.updateRideStatus(rideId, request)
        );
    }
    
    @PutMapping("/{rideId}/cancel")
    public ResponseEntity<RideResponse> cancelRide(
            @PathVariable Long rideId) {

        return ResponseEntity.ok(
                rideService.cancelRide(rideId)
        );
    }
}