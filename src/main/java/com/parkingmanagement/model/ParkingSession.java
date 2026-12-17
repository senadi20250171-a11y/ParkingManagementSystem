package com.parkingmanagement.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ParkingSession {

    private Long id;
    private Vehicle vehicle;
    private Space space;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal totalCharge;

    public ParkingSession(Long id, Vehicle vehicle, Space space,
                          LocalDateTime startTime) {
        this.id = id;
        this.vehicle = vehicle;
        this.space = space;
        this.startTime = startTime;
        this.totalCharge = BigDecimal.ZERO;
    }

    public Long getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Space getSpace() {
        return space;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public BigDecimal getTotalCharge() {
        return totalCharge;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public void setTotalCharge(BigDecimal totalCharge) {
        this.totalCharge = totalCharge;
    }

    public boolean isActive() {
        return endTime == null;
    }
}