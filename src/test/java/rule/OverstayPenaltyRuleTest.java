package com.parkingmanagement.rule;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OverstayPenaltyRuleTest {

    private final OverstayPenaltyRule rule = new OverstayPenaltyRule();

    OverstayPenaltyRuleTest() {
        ReflectionTestUtils.setField(rule, "limitHours", 8L);
        ReflectionTestUtils.setField(rule, "penalty", new BigDecimal("500"));
    }

    @Test
    void shouldReturnPenaltyWhenParkingExceedsEightHours() {
        Duration duration = Duration.ofHours(9);

        BigDecimal penalty = rule.calculatePenalty(duration);

        assertEquals(new BigDecimal("500"), penalty);
    }

    @Test
    void shouldReturnZeroWhenParkingIsLessThanEightHours() {
        Duration duration = Duration.ofHours(5);

        BigDecimal penalty = rule.calculatePenalty(duration);

        assertEquals(BigDecimal.ZERO, penalty);
    }

    @Test
    void shouldReturnZeroWhenParkingIsExactlyEightHours() {
        Duration duration = Duration.ofHours(8);

        BigDecimal penalty = rule.calculatePenalty(duration);

        assertEquals(BigDecimal.ZERO, penalty);
    }

    @Test
    void shouldReturnPenaltyWhenParkingExceedsEightHoursByOneMinute() {
        Duration duration = Duration.ofHours(8).plusMinutes(1);

        BigDecimal penalty = rule.calculatePenalty(duration);

        assertEquals(new BigDecimal("500"), penalty);
    }
}