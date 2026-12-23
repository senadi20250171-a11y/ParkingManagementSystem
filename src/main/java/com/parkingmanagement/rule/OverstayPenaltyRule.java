package com.parkingmanagement.rule;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Duration;

@Component
@ConditionalOnProperty(
        name = "parking.penalty.rule",
        havingValue = "overstay"
)
public class OverstayPenaltyRule implements ParkingPenaltyRule {

    @Value("${parking.overstay.limit-hours:8}")
    private long limitHours;

    @Value("${parking.overstay.penalty:500}")
    private BigDecimal penalty;

    @Override
    public BigDecimal calculatePenalty(Duration parkingDuration) {

        long hours = parkingDuration.toHours();

        if (hours > limitHours) {
            return penalty;
        }

        return BigDecimal.ZERO;
    }
}