package com.fleetiq.backend.driver;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @GetMapping
    public List<DriverResponse> getAllDrivers() {
        return driverService.getAllDrivers()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public DriverResponse getDriverById(@PathVariable UUID id) {
        return toResponse(driverService.getDriverById(id));
    }

    private DriverResponse toResponse(Driver driver) {
        return new DriverResponse(
                driver.getId(),
                driver.getStatus(),
                driver.getCurrentLat(),
                driver.getCurrentLng()
        );
    }

    public record DriverResponse(
            UUID id,
            Driver.Status status,
            Double currentLat,
            Double currentLng
    ) {}
}