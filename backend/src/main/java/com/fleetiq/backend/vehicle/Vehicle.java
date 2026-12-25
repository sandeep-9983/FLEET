package com.fleetiq.backend.vehicle;

import com.fleetiq.backend.driver.Driver;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id = UUID.randomUUID();

    @Column(name = "license_plate", nullable = false, unique = true, length = 50)
    @NotBlank
    @Size(max = 50)
    private String licensePlate;

    @Column(name = "model", nullable = false, length = 255)
    @NotBlank
    @Size(max = 255)
    private String model;

    @Column(name = "capacity_weight", nullable = false)
    private Double capacityWeight; // in kg

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private Status status = Status.AVAILABLE;

    @OneToOne
    @JoinColumn(name = "driver_id", nullable = true)
    private Driver driver;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum Status {
        AVAILABLE, BUSY, OFFLINE, UNAVAILABLE, MAINTENANCE
    }
}
