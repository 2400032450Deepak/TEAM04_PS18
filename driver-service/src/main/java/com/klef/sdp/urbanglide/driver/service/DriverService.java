package com.klef.sdp.urbanglide.driver.service;

import com.klef.sdp.urbanglide.driver.dto.DriverProfileRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverResponse;
import com.klef.sdp.urbanglide.driver.dto.DriverStatusRequest;
import com.klef.sdp.urbanglide.driver.dto.LocationRequest;
import com.klef.sdp.urbanglide.driver.entity.DriverStatus;

import java.util.List;
import java.util.Map;

public interface DriverService {

    DriverResponse createDriver(DriverRequest request);

    DriverResponse getDriverById(Long driverId);

    List<DriverResponse> getAllDrivers();

    List<DriverResponse> getAvailableDrivers();

    List<DriverResponse> getNearbyAvailableDrivers(Double lat, Double lng, Double radiusKm);

    /** Returns ride history for a driver.
     * TODO: replace stub with a Feign call to ride-service once that client is wired up. */
    List<Map<String, Object>> getRideHistory(Long driverId);

    DriverResponse updateStatus(Long driverId, DriverStatusRequest request);

    DriverResponse updateLocation(Long driverId, LocationRequest request);

    DriverResponse updateProfile(Long driverId, DriverProfileRequest request);
}
