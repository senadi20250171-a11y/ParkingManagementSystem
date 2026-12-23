package com.parkingmanagement.rule;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Duration;

@Component
@ConditionalOnProperty(
        name = "parking.penalty.rule",
        havingValue = "standard",
        matchIfMissing = true
)
public class StandardParkingPenaltyRule implements ParkingPenaltyRule {

    @Override
    public BigDecimal calculatePenalty(Duration parkingDuration) {
        return BigDecimal.ZERO;
    }
}