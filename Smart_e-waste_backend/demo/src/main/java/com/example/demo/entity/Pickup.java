package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pickups")
public class Pickup {

    public enum Status {
        SCHEDULED,
        COMPLETED,
        CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pickupAgentName;
    private String pickupAgentPhone;

    private LocalDateTime scheduledTime;

    @Enumerated(EnumType.STRING)
    private Status status;

    @OneToOne
    @JoinColumn(name = "request_id", nullable = false, unique = true)
    private EwasteRequest request;

    public Pickup() {}

    /* ===== GETTERS & SETTERS ===== */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPickupAgentName() {
        return pickupAgentName;
    }

    public void setPickupAgentName(String pickupAgentName) {
        this.pickupAgentName = pickupAgentName;
    }

    public String getPickupAgentPhone() {
        return pickupAgentPhone;
    }

    public void setPickupAgentPhone(String pickupAgentPhone) {
        this.pickupAgentPhone = pickupAgentPhone;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public EwasteRequest getRequest() {
        return request;
    }

    public void setRequest(EwasteRequest request) {
        this.request = request;
    }
}
