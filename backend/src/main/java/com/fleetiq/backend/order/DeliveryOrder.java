package com.fleetiq.backend.order;

import com.fleetiq.backend.driver.Driver;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "delivery_orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryOrder {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id = UUID.randomUUID();

    @Column(name = "order_number", nullable = false, unique = true, length = 100)
    @NotBlank
    @Size(max = 100)
    private String orderNumber;

    @Column(name = "pickup_address", nullable = false)
    @NotBlank
    private String pickupAddress;

    @Column(name = "delivery_address", nullable = false)
    @NotBlank
    private String deliveryAddress;

    @Column(name = "weight", nullable = false)
    private Double weight; // in kg
    @Enumerated(EnumType.STRING)
@Column(name = "priority", length = 50)
private Priority priority = Priority.NORMAL;

   

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 50)
    private Status status = Status.CREATED;

    @Column(name = "deadline")
    private LocalDateTime deadline;

    @ManyToOne
    @JoinColumn(name = "assigned_to_driver_id")
    private Driver assignedToDriver;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum Priority { NORMAL, HIGH, URGENT }

    public enum Status {
        CREATED, PENDING, ASSIGNED, ACCEPTED, PICKED_UP, IN_TRANSIT, DELIVERED, CANCELLED, FAILED
    }
}
