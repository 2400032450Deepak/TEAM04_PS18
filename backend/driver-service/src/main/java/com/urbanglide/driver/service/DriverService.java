package com.urbanglide.driver.service;

import com.urbanglide.driver.dto.AvailabilityRequest;
import com.urbanglide.driver.dto.DriverRequest;
import com.urbanglide.driver.dto.DriverResponse;

import java.util.List;

public interface DriverService {

    DriverResponse createDriver(DriverRequest request);

    DriverResponse getDriverById(Long driverId);

    List<DriverResponse> getAllDrivers();

    List<DriverResponse> getAvailableDrivers();

    DriverResponse updateAvailability(Long driverId, AvailabilityRequest request);
}
