package com.klef.sdp.urbanglide.ride.controller;

import com.klef.sdp.urbanglide.ride.dto.DriverResponse;
import com.klef.sdp.urbanglide.ride.dto.RideRequest;
import com.klef.sdp.urbanglide.ride.dto.RideResponse;
import com.klef.sdp.urbanglide.ride.dto.RideStatusRequest;
import com.klef.sdp.urbanglide.ride.service.RideService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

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

    // Real Ride -> Driver Feign call happens inside rideService.assignDriver()
    @PutMapping("/{rideId}/assign-driver")
    public ResponseEntity<RideResponse> assignDriver(
            @PathVariable Long rideId) {

        return ResponseEntity.ok(
                rideService.assignDriver(rideId)
        );
    }

    // Real Ride -> Payment Feign call happens inside rideService.completeRide()
    @PutMapping("/{rideId}/complete")
    public ResponseEntity<RideResponse> completeRide(
            @PathVariable Long rideId,
            @RequestParam BigDecimal amount) {

        return ResponseEntity.ok(
                rideService.completeRide(rideId, amount)
        );
    }

    // Returns all drivers that are available and not currently on a ride
    @GetMapping("/available-drivers")
    public ResponseEntity<List<DriverResponse>> getAvailableDrivers() {
        return ResponseEntity.ok(rideService.getAvailableDrivers());
    }
}
