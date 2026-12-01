package dev.lisek.hrcalc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HRCalculatorTest {

    @Test
    public void testValidMaxHR() {
        var result = HRCalculator.calculateMaxHR(25);
        assertEquals(195, result);
    }

    @Test
    public void testInvalidMaxHR_ageTooHigh() {
        assertThrows(IllegalArgumentException.class,
            () -> HRCalculator.calculateMaxHR(500));
    }

    @Test
    public void testInvalidMaxHR_ageTooLow() {
        assertThrows(IllegalArgumentException.class,
            () -> HRCalculator.calculateMaxHR(-1));
    }

    @Test
    public void testMaxHR_boundaries() {
        assertEquals(220, HRCalculator.calculateMaxHR(0));
        assertEquals(100, HRCalculator.calculateMaxHR(120));
    }

    @Test
    public void testWorkoutZone_allZonesAndBoundaries() {
        // age = 20 -> maxHR = 200
        assertEquals("Resting", HRCalculator.getWorkoutZone(20, 1));
        assertEquals("Resting", HRCalculator.getWorkoutZone(20, 99));
        assertEquals("Recovery", HRCalculator.getWorkoutZone(20, 100));
        assertEquals("Recovery", HRCalculator.getWorkoutZone(20, 119));
        assertEquals("Fat Burn", HRCalculator.getWorkoutZone(20, 120));
        assertEquals("Fat Burn", HRCalculator.getWorkoutZone(20, 139));
        assertEquals("Aerobic", HRCalculator.getWorkoutZone(20, 140));
        assertEquals("Aerobic", HRCalculator.getWorkoutZone(20, 159));
        assertEquals("Anaerobic", HRCalculator.getWorkoutZone(20, 160));
        assertEquals("Anaerobic", HRCalculator.getWorkoutZone(20, 179));
        assertEquals("VO2 Max", HRCalculator.getWorkoutZone(20, 180));
        assertEquals("VO2 Max", HRCalculator.getWorkoutZone(20, 200));

        // PDF example: age 40 (maxHR = 180), 150 BPM (~83%)
        assertEquals("Anaerobic", HRCalculator.getWorkoutZone(40, 150));
    }

    @Test
    public void testWorkoutZone_invalidInputs() {
        assertThrows(IllegalArgumentException.class,
            () -> HRCalculator.getWorkoutZone(20, 0));
        assertThrows(IllegalArgumentException.class,
            () -> HRCalculator.getWorkoutZone(20, -10));
        assertThrows(IllegalArgumentException.class,
            () -> HRCalculator.getWorkoutZone(-1, 120));
        assertThrows(IllegalArgumentException.class,
            () -> HRCalculator.getWorkoutZone(121, 120));
    }
}
