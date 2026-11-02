package com.klef.sdp.urbanglide.driver.service;

import com.klef.sdp.urbanglide.driver.dto.AvailabilityRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverResponse;

import java.util.List;

public interface DriverService {

    DriverResponse createDriver(DriverRequest request);

    DriverResponse getDriverById(Long driverId);

    List<DriverResponse> getAllDrivers();

    List<DriverResponse> getAvailableDrivers();

    DriverResponse updateAvailability(Long driverId, AvailabilityRequest request);

    List<DriverResponse> getNearbyAvailableDrivers(Double lat, Double lng, Double radiusKm);

    DriverResponse updateOnRideStatus(Long driverId, boolean onRide);
}
