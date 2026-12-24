package rule;

import com.parkingmanagement.rule.OverstayPenaltyRule;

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
        BigDecimal result = rule.calculatePenalty(Duration.ofHours(9));
        assertEquals(new BigDecimal("500"), result);
    }

    @Test
    void shouldReturnZeroWhenParkingIsLessThanEightHours() {
        BigDecimal result = rule.calculatePenalty(Duration.ofHours(5));
        assertEquals(BigDecimal.ZERO, result);
    }

    @Test
    void shouldReturnZeroWhenParkingIsExactlyEightHours() {
        BigDecimal result = rule.calculatePenalty(Duration.ofHours(8));
        assertEquals(BigDecimal.ZERO, result);
    }

    @Test
    void shouldReturnPenaltyWhenParkingExceedsEightHoursByOneMinute() {
        BigDecimal result = rule.calculatePenalty(
                Duration.ofHours(8).plusMinutes(1)
        );
        assertEquals(new BigDecimal("500"), result);
    }
}