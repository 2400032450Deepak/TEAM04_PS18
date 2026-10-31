package com.klef.sdp.urbanglide.driver.controller;

import com.klef.sdp.urbanglide.driver.dto.AvailabilityRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverResponse;
import com.klef.sdp.urbanglide.driver.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping
    public ResponseEntity<DriverResponse> createDriver(
            @Valid @RequestBody DriverRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(driverService.createDriver(request));
    }

    @GetMapping
    public ResponseEntity<List<DriverResponse>> getAllDrivers() {
        return ResponseEntity.ok(driverService.getAllDrivers());
    }

    @GetMapping("/available")
    public ResponseEntity<List<DriverResponse>> getAvailableDrivers() {
        return ResponseEntity.ok(driverService.getAvailableDrivers());
    }

    @GetMapping("/{driverId}")
    public ResponseEntity<DriverResponse> getDriver(
            @PathVariable Long driverId) {
        return ResponseEntity.ok(driverService.getDriverById(driverId));
    }

    @PutMapping("/{driverId}/availability")
    public ResponseEntity<DriverResponse> updateAvailability(
            @PathVariable Long driverId,
            @RequestBody AvailabilityRequest request) {
        return ResponseEntity.ok(
                driverService.updateAvailability(driverId, request)
        );
    }
}
