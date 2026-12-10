# Project Overview

## Problem
A computer administrator needs a quick view of the health of the machine currently running the monitor.

## Solution
SmartOps collects a one-time local snapshot of CPU, memory, disk, and network-interface information through the OSHI Java library. It compares selected measurements with configurable warning thresholds.

## Main components
- `SmartOpsApplication`: application entry point and metric display.
- `MonitoringThresholds`: configurable warning limits and threshold checks.
- `MonitoringThresholdsTest`: automated tests for threshold boundary behavior.

## Data flow
1. The application creates an OSHI `SystemInfo` object.
2. Hardware and operating-system APIs expose local metrics.
3. The application calculates usage percentages.
4. Threshold logic determines whether a warning should be displayed.
5. Results are printed to the console.

## Current scope
This version is a local console snapshot. It does not yet collect remote-server data, store historical metrics, send email/SMS notifications, or host a browser dashboard.
