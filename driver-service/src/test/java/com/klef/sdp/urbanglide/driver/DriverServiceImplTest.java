package com.klef.sdp.urbanglide.driver;

import com.klef.sdp.urbanglide.driver.dto.AvailabilityRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverRequest;
import com.klef.sdp.urbanglide.driver.dto.DriverResponse;
import com.klef.sdp.urbanglide.driver.entity.Driver;
import com.klef.sdp.urbanglide.driver.repository.DriverRepository;
import com.klef.sdp.urbanglide.driver.service.DriverServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * JUnit 5 unit tests for DriverServiceImpl.
 * No Spring context — DriverRepository is mocked.
 */
@ExtendWith(MockitoExtension.class)
class DriverServiceImplTest {

    @Mock
    private DriverRepository driverRepository;

    @InjectMocks
    private DriverServiceImpl driverService;

    // ── createDriver ──────────────────────────────────────────────────────

    @Test
    void createDriver_savesAndReturnsResponse() {
        DriverRequest req = new DriverRequest("John", "Toyota Prius", true, 12.9, 77.6);
        Driver saved = buildDriver(1L, "John", "Toyota Prius", true, 12.9, 77.6, false);
        when(driverRepository.save(any(Driver.class))).thenReturn(saved);

        DriverResponse response = driverService.createDriver(req);

        assertEquals(1L, response.getDriverId());
        assertEquals("John", response.getName());
        assertTrue(response.isAvailability());
        verify(driverRepository).save(any(Driver.class));
    }

    // ── getDriverById ─────────────────────────────────────────────────────

    @Test
    void getDriverById_found_returnsResponse() {
        Driver driver = buildDriver(2L, "Jane", "Honda Civic", true, null, null, false);
        when(driverRepository.findById(2L)).thenReturn(Optional.of(driver));

        DriverResponse response = driverService.getDriverById(2L);

        assertEquals(2L, response.getDriverId());
        assertEquals("Jane", response.getName());
    }

    @Test
    void getDriverById_notFound_throwsRuntimeException() {
        when(driverRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> driverService.getDriverById(99L));
        assertTrue(ex.getMessage().contains("99"));
    }

    // ── getAllDrivers ──────────────────────────────────────────────────────

    @Test
    void getAllDrivers_returnsMappedList() {
        Driver d1 = buildDriver(1L, "A", "Car1", true, null, null, false);
        Driver d2 = buildDriver(2L, "B", "Car2", false, null, null, true);
        when(driverRepository.findAll()).thenReturn(Arrays.asList(d1, d2));

        List<DriverResponse> result = driverService.getAllDrivers();

        assertEquals(2, result.size());
        assertEquals("A", result.get(0).getName());
        assertEquals("B", result.get(1).getName());
    }

    @Test
    void getAllDrivers_empty_returnsEmptyList() {
        when(driverRepository.findAll()).thenReturn(Collections.emptyList());

        List<DriverResponse> result = driverService.getAllDrivers();

        assertTrue(result.isEmpty());
    }

    // ── getAvailableDrivers ───────────────────────────────────────────────

    @Test
    void getAvailableDrivers_returnsOnlyAvailableNotOnRide() {
        Driver d = buildDriver(3L, "C", "Bike", true, null, null, false);
        when(driverRepository.findByAvailabilityTrueAndOnRideFalse())
                .thenReturn(List.of(d));

        List<DriverResponse> result = driverService.getAvailableDrivers();

        assertEquals(1, result.size());
        assertTrue(result.get(0).isAvailability());
        assertFalse(result.get(0).isOnRide());
    }

    // ── updateAvailability ────────────────────────────────────────────────

    @Test
    void updateAvailability_updatesFieldAndSaves() {
        Driver driver = buildDriver(4L, "D", "Van", true, null, null, false);
        when(driverRepository.findById(4L)).thenReturn(Optional.of(driver));

        Driver updated = buildDriver(4L, "D", "Van", false, null, null, false);
        when(driverRepository.save(driver)).thenReturn(updated);

        AvailabilityRequest req = new AvailabilityRequest(false);
        DriverResponse response = driverService.updateAvailability(4L, req);

        assertFalse(response.isAvailability());
        verify(driverRepository).save(driver);
    }

    @Test
    void updateAvailability_notFound_throwsRuntimeException() {
        when(driverRepository.findById(77L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> driverService.updateAvailability(77L, new AvailabilityRequest(false)));
    }

    // ── updateOnRideStatus ────────────────────────────────────────────────

    @Test
    void updateOnRideStatus_setsOnRideAndSaves() {
        Driver driver = buildDriver(5L, "E", "Truck", true, null, null, false);
        when(driverRepository.findById(5L)).thenReturn(Optional.of(driver));

        Driver onRide = buildDriver(5L, "E", "Truck", true, null, null, true);
        when(driverRepository.save(driver)).thenReturn(onRide);

        DriverResponse response = driverService.updateOnRideStatus(5L, true);

        assertTrue(response.isOnRide());
        verify(driverRepository).save(driver);
    }

    // ── getNearbyAvailableDrivers ─────────────────────────────────────────

    @Test
    void getNearbyAvailableDrivers_filtersDriversWithinRadius() {
        // Reference point: Bangalore ~12.97, 77.59
        // Driver within ~1 km
        Driver near = buildDriver(6L, "Near", "Car", true, 12.975, 77.595, false);
        // Driver far away (~500 km)
        Driver far = buildDriver(7L, "Far", "Car", true, 17.39, 78.49, false);

        when(driverRepository.findByAvailabilityTrueAndOnRideFalse())
                .thenReturn(Arrays.asList(near, far));

        List<DriverResponse> result =
                driverService.getNearbyAvailableDrivers(12.97, 77.59, 5.0);

        assertEquals(1, result.size());
        assertEquals("Near", result.get(0).getName());
    }

    @Test
    void getNearbyAvailableDrivers_driversWithNullCoords_excluded() {
        Driver noCoords = buildDriver(8L, "NoCoord", "Car", true, null, null, false);
        when(driverRepository.findByAvailabilityTrueAndOnRideFalse())
                .thenReturn(List.of(noCoords));

        List<DriverResponse> result =
                driverService.getNearbyAvailableDrivers(12.97, 77.59, 50.0);

        assertTrue(result.isEmpty());
    }

    // ── helper ────────────────────────────────────────────────────────────

    private Driver buildDriver(Long id, String name, String vehicle,
                                boolean available, Double lat, Double lng, boolean onRide) {
        Driver d = new Driver();
        d.setDriverId(id);
        d.setName(name);
        d.setVehicleDetails(vehicle);
        d.setAvailability(available);
        d.setLatitude(lat);
        d.setLongitude(lng);
        d.setOnRide(onRide);
        return d;
    }
}
