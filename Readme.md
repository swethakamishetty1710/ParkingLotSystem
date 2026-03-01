# 🚗 Parking Lot Management System

A Spring Boot–based backend application that manages parking lot operations including:

- Vehicle Entry
- Vehicle Exit
- Spot Allocation
- Ticket Generation
- Pricing Strategy (Strategy Pattern)
- Concurrency Handling (Optimistic Locking)

---

# 🏗️ Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA (Hibernate)
- H2 / MySQL
- Lombok
- Jackson
- Maven

---

# ✨ Features

## Vehicle Entry
- Allocates appropriate parking spot
- Generates parking ticket
- Uses Optimistic Locking for concurrency safety

## Vehicle Exit
- Calculates parking fee using Strategy Pattern
- Marks spot as available
- Closes ticket

##  Concurrency Handling
- `@Version` for Optimistic Locking
- `@Transactional` for atomic operations

## ✅ Pricing Strategy Pattern
- `HourlyPricingStrategy`
- `FlatRatePricingStrategy`
- Easily extendable for new pricing rules

## ✅ Global Exception Handling
- `@RestControllerAdvice`
- Custom exceptions
- Structured error responses

---

# 📦 Project Structure

```
src/main/java/com/airtribe/parkinglotsystem
│
├── controller
├── service
├── repository
├── entity
├── strategy
├── exception
└── enums
```

---

# 📊 Class Diagram (Mermaid)


```mermaid
classDiagram

class ParkingLot {
    Long id
    String name
    List~ParkingSpot~ spots
    List~Ticket~ tickets
}

class ParkingSpot {
    Long id
    VehicleType vehicleType
    SpotStatus status
    Long version
    ParkingLot parkingLot
}

class Vehicle {
    Long id
    String licensePlate
    VehicleType vehicleType
}

class Ticket {
    Long id
    LocalDateTime entryTime
    LocalDateTime exitTime
    Double amount
    TicketStatus status
    Vehicle vehicle
    ParkingSpot parkingSpot
    ParkingLot parkingLot
}

class PricingStrategy {
    <<interface>>
    calculatePrice(entryTime, exitTime)
}

class HourlyPricingStrategy {
    calculatePrice(entryTime, exitTime)
}

class FlatRatePricingStrategy {
    calculatePrice(entryTime, exitTime)
}

class SpotAllocationService {
    allocateSpot(vehicleType)
}

class TicketService {
    checkIn()
    checkOut()
}

ParkingLot "1" --> "*" ParkingSpot
ParkingLot "1" --> "*" Ticket
ParkingSpot "*" --> "1" ParkingLot
Ticket "*" --> "1" ParkingSpot
Ticket "*" --> "1" Vehicle
Ticket "*" --> "1" ParkingLot

PricingStrategy <|.. HourlyPricingStrategy
PricingStrategy <|.. FlatRatePricingStrategy

TicketService --> SpotAllocationService
TicketService --> PricingStrategy
```

---

# 🔐 Concurrency Handling

`ParkingSpot` uses Optimistic Locking:

```java
@Version
private Long version;
```

If two transactions attempt to update the same parking spot:
- One succeeds
- The other fails with `OptimisticLockException`

All entry and exit operations are wrapped inside `@Transactional` methods to ensure atomicity.

---

# 💰 Pricing Strategy Pattern

## Interface

```java
public interface PricingStrategy {
    double calculatePrice(LocalDateTime entryTime, LocalDateTime exitTime);
}
```

## Implementations

- HourlyPricingStrategy
- FlatRatePricingStrategy

This design allows easy extension for:

- Weekend pricing
- Peak-hour pricing
- Membership discounts
- Dynamic surge pricing

---

# 🚀 API Endpoints

## Create Parking Lot
```
POST /parkinglot
```

## Add Parking Spot
```
POST /parkinglot/{id}/spot
```

## Vehicle Entry
```
POST /entry?licensePlate=KA01AB1234&vehicleType=CAR
```

## Vehicle Exit
```
POST /exit/{ticketId}
```

## Check Availability
```
GET /availability/{parkingLotId}
```

---

# 🧠 Design Patterns Used

- Strategy Pattern
- Repository Pattern
- Service Layer Pattern
- Global Exception Handling Pattern
- Optimistic Locking

