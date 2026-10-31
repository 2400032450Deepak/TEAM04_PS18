package com.klef.sdp.urbanglide.driver.service;

import com.klef.sdp.urbanglide.driver.dto.AvailabilityRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverResponse;
import com.klef.sdp.urbanglide.driver.entity.Driver;
import com.klef.sdp.urbanglide.driver.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;

    public DriverServiceImpl(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    @Override
    public DriverResponse createDriver(DriverRequest request) {
        Driver driver = new Driver();
        driver.setName(request.getName());
        driver.setVehicleDetails(request.getVehicleDetails());
        driver.setAvailability(request.isAvailability());

        return mapToResponse(driverRepository.save(driver));
    }

    @Override
    public DriverResponse getDriverById(Long driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found with id: " + driverId));

        return mapToResponse(driver);
    }

    @Override
    public List<DriverResponse> getAllDrivers() {
        return driverRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<DriverResponse> getAvailableDrivers() {
        return driverRepository.findByAvailabilityTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public DriverResponse updateAvailability(
            Long driverId, AvailabilityRequest request) {

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found with id: " + driverId));

        driver.setAvailability(request.isAvailability());

        return mapToResponse(driverRepository.save(driver));
    }

    private DriverResponse mapToResponse(Driver driver) {
        DriverResponse response = new DriverResponse();
        response.setDriverId(driver.getDriverId());
        response.setName(driver.getName());
        response.setVehicleDetails(driver.getVehicleDetails());
        response.setAvailability(driver.isAvailability());
        return response;
    }
}
