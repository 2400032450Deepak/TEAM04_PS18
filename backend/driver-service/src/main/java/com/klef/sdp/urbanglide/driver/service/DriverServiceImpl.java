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
        return driverRepository.findByAvailabilityTrueAndOnRideFalse()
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
        response.setLatitude(driver.getLatitude());
        response.setLongitude(driver.getLongitude());
        response.setOnRide(driver.isOnRide());
        return response;
    }

    @Override
    public List<DriverResponse> getNearbyAvailableDrivers(Double lat, Double lng, Double radiusKm) {
        List<Driver> drivers = driverRepository.findByAvailabilityTrueAndOnRideFalse();
        return drivers.stream()
                .filter(d -> d.getLatitude() != null && d.getLongitude() != null)
                .filter(d -> haversineDistance(lat, lng, d.getLatitude(), d.getLongitude()) <= radiusKm)
                .map(this::mapToResponse)
                .collect(java.util.stream.Collectors.toList());
    }

    private double haversineDistance(double lat1, double lon1, double lat2, double lon2) {
        double earthRadius = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return earthRadius * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    @Override
    public DriverResponse updateOnRideStatus(Long driverId, boolean onRide) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + driverId));
        driver.setOnRide(onRide);
        return mapToResponse(driverRepository.save(driver));
    }
}
