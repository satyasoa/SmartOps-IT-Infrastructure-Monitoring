# SmartOps – IT Infrastructure Monitoring

SmartOps is a Java-based **local monitoring demo** that reads operating-system metrics from the computer on which it runs. It displays CPU load, memory use, disk capacity, and network interface information, then reports threshold-based warnings.

> **Project scope:** This is a portfolio/learning application. It monitors the machine running the program; it is not a hosted multi-server monitoring platform, does not send remote alerts, and does not provide a web dashboard.

## Features

- CPU utilization sampling
- Physical memory usage
- Disk capacity and available space for mounted file stores
- Network interface status and traffic counters
- Configurable CPU, memory, and disk warning thresholds
- Unit tests for threshold evaluation

## Technology

- Java 17+
- Maven
- OSHI (Operating System and Hardware Information)
- JUnit 5

## Requirements

- JDK 17 or newer
- Maven 3.8+ (or Eclipse with Maven integration)
- Internet access the first time Maven downloads dependencies

Your installed Java version can be newer than 17. The project is configured to compile for Java 17.

## Run from a terminal

From the folder containing `pom.xml`:

```bash
mvn clean test
mvn exec:java
```

The first run may take a little longer while Maven downloads dependencies.

## Run in Eclipse

1. Open Eclipse.
2. Choose **File → Import → Maven → Existing Maven Projects**.
3. Browse to the extracted `SmartOps-IT-Infrastructure-Monitoring` folder.
4. Select the project and click **Finish**.
5. Right-click the project → **Maven → Update Project**.
6. Open `src/main/java/com/smartops/monitoring/SmartOpsApplication.java`.
7. Right-click the file → **Run As → Java Application**.

## Configuration

Default warning thresholds are in `MonitoringThresholds.java`:

- CPU: 80%
- Memory: 85%
- Disk: 90%

Change these values to experiment with the alert logic.

## Example output

Actual values depend on the computer and operating system:

```text
SMARTOPS - IT INFRASTRUCTURE MONITOR
CPU utilization:       12.4%
Memory usage:          63.8% (10.2 GB / 16.0 GB)
Disk:                  /  71.5% used
Network:               Wi-Fi (up)
Alerts:                No threshold warnings
```

## Limitations and next improvements

- Metrics are local to the host running the program.
- CPU readings can vary by operating system and hardware.
- Network values are cumulative interface counters, not network speed tests.
- Some operating systems may restrict access to certain hardware metrics.
- Useful next steps: scheduled sampling, CSV/JSON export, remote host collection, persistent alert history, and a web dashboard.

## Interview preparation

Be ready to explain:
1. How OSHI reads operating-system and hardware information.
2. How used memory is calculated: `(total - available) / total * 100`.
3. How disk usage is calculated: `(total - usable) / total * 100`.
4. How thresholds turn metric values into warning messages.
5. Why this demo monitors the local machine rather than multiple remote servers.

Only describe features you have personally run and understood.
