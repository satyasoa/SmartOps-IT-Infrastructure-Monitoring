package com.smartops.monitoring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonitoringThresholdsTest {

    @Test
    void cpuAtThresholdIsHigh() {
        assertTrue(MonitoringThresholds.isCpuHigh(80.0));
        assertFalse(MonitoringThresholds.isCpuHigh(79.9));
    }

    @Test
    void memoryAtThresholdIsHigh() {
        assertTrue(MonitoringThresholds.isMemoryHigh(85.0));
        assertFalse(MonitoringThresholds.isMemoryHigh(84.9));
    }

    @Test
    void diskAtThresholdIsHigh() {
        assertTrue(MonitoringThresholds.isDiskHigh(90.0));
        assertFalse(MonitoringThresholds.isDiskHigh(89.9));
    }
}
