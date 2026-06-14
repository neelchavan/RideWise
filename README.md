# RideWise: A Low-Level Design Ride-Sharing System

A pure Java, console-based ride-sharing system demonstrating SOLID principles, the Strategy Pattern, and good low-level design practices. No frameworks, no database — everything lives in memory.

## Design Patterns & Principles

### Strategy Pattern

**Ride Matching Strategies:**
- Swap implementations via `RideMatchingStrategy` interface
- `NearestDriverStrategy`: Picks first active driver (placeholder for geo-based selection)
- `LeastActiveDriverStrategy`: Balances load by picking driver with fewest completed rides

**Fare Strategies:**
- Swap implementations via `FareStrategy` interface
- `DefaultFareStrategy`: Base fare (₹50) + per-km (₹10)
- `PeakHourFareStrategy`: Decorates default fare with 1.5× multiplier

### SOLID Principles

- **S** — Each service has one responsibility (DriverService, RiderService, RideService)
- **O** — Services are open for extension (new strategies) without modifying existing code
- **L** — Implementations honor interface contracts (all strategies work with ride matching/fare logic)
- **I** — Services expose only necessary methods (no bloated interfaces)
- **D** — Services depend on abstractions (interfaces), not concrete implementations

## Architecture

```
src/
├── com/airtribe/ridewise/
│   ├── Main.java                      # Console entry point
│   ├── model/
│   │   ├── Rider.java                 # Rider entity
│   │   ├── Driver.java                # Driver entity + state
│   │   ├── Ride.java                  # Ride entity + lifecycle
│   │   ├── FareReceipt.java           # Fare calculation result
│   │   ├── RideStatus.java            # Enum: REQUESTED, ASSIGNED, COMPLETED, CANCELLED
│   │   └── VehicleType.java           # Enum: SEDAN, HATCHBACK, SUV, BIKE
│   ├── strategy/
│   │   ├── RideMatchingStrategy.java  # Interface for driver selection
│   │   ├── NearestDriverStrategy.java # Picks first active driver
│   │   ├── LeastActiveDriverStrategy.java # Balances workload
│   │   ├── FareStrategy.java          # Interface for fare calculation
│   │   ├── DefaultFareStrategy.java   # Base + per-km fare
│   │   └── PeakHourFareStrategy.java  # Applies 1.5x multiplier
│   ├── service/
│   │   ├── DriverService.java         # Interface for driver ops
│   │   ├── InMemoryDriverService.java # In-memory implementation
│   │   ├── RiderService.java          # Interface for rider ops
│   │   ├── InMemoryRiderService.java  # In-memory implementation
│   │   ├── RideService.java           # Interface for ride ops
│   │   └── InMemoryRideService.java   # In-memory implementation
│   ├── util/
│   │   └── IdGenerator.java           # Thread-safe ID generation utility
│   ├── exception/
│   │   └── NoDriverAvailableException.java # Exception: no drivers available
│   └── tests/ (legacy placeholders)
└── test/java/
    └── com/airtribe/ridewise/tests/
        ├── StrategyTests.java         # 10 strategy tests
        ├── ModelTests.java            # 10 model tests
        ├── ServiceTests.java          # 11 service tests
        └── UtilTests.java             # 3 utility tests
```

## Building

### Prerequisites
- Java 17+
- zsh or bash shell

### Compile All Sources

```bash
mkdir -p out
javac -d out $(find src/com -name "*.java")
```

### Compile Tests

Download JUnit 5 console launcher (one-time):
```bash
mkdir -p lib
curl -L -o lib/junit-platform-console-standalone-1.10.0.jar \
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.0/junit-platform-console-standalone-1.10.0.jar
```

Then compile tests:
```bash
javac -d out -cp lib/junit-platform-console-standalone-1.10.0.jar:out $(find src/test -name "*.java")
```

## Running

### Interactive Console Application

```bash
java -cp out com.airtribe.ridewise.Main
```

The menu provides:
1. **Register Rider** — Add a new rider by name
2. **Register Driver** — Add a new driver with vehicle type
3. **Request Ride** — Select a rider, specify distance, peak time, matching strategy, and generate a fare
4. **Complete Ride** — Mark a ride as completed (increments driver's completed rides count)
5. **List Drivers** — Show all registered drivers with status
6. **List Riders** — Show all registered riders
7. **List Rides** — Show all rides with status and fare
0. **Exit** — Quit the application

#### Quick Example Session

```
=== RideWise Menu ===
1) Register Rider
2) Register Driver
...
Enter choice: 1
Rider name: Alice
Registered rider: Rider{id='rider-1', name='Alice'}

Enter choice: 2
Driver name: Bob
Vehicle type (SEDAN/HATCHBACK/SUV/BIKE): SEDAN
Registered driver: Driver{id='driver-1', name='Bob', vehicleType=SEDAN, active=true}

Enter choice: 3
Select rider:
1) Rider{id='rider-1', name='Alice'}
Enter rider number: 1
Distance (km): 10
Peak time? (y/n): y
Matching strategy (1=Nearest, 2=LeastActive) [1]: 1

Ride requested/assigned: Ride{id='ride-1', rider=..., driver=..., status=ASSIGNED, distanceKm=10, peakTime=true}
Fare: FareReceipt{rideId='fare-1', amount=225.0, breakdown='base=50.00 + perKm=10.00 * distance=10km | peakMultiplier=1.50'}

Enter choice: 0
Goodbye
```

### Run All Unit Tests

```bash
java -jar lib/junit-platform-console-standalone-1.10.0.jar --class-path out --scan-class-path
```

**Current Status**: ✅ 34 tests, all passing

#### Test Summary
- **StrategyTests** (10): Driver selection and fare calculation strategies
- **ModelTests** (10): Entity models and state transitions
- **ServiceTests** (11): Service layer integration and error handling
- **UtilTests** (3): ID generator uniqueness and format