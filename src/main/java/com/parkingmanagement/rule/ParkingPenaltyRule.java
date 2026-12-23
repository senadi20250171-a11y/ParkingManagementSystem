package com.parkingmanagement.rule;

import java.math.BigDecimal;
import java.time.Duration;

public interface ParkingPenaltyRule {

    BigDecimal calculatePenalty(Duration parkingDuration);
}