# ColdChain Platform – Storage Bounded Context

## Overview

ColdChain Platform is a RESTful API designed to manage cold storage capacity reservations within Ransa's logistics centers in Peru.

The application belongs to the Storage Bounded Context and provides functionality for querying cold rooms and registering storage bookings. It ensures efficient capacity management, prevents overbooking, and guarantees exclusive access to each cold room's reception point.

The platform follows Domain-Driven Design (DDD), Layered Architecture, and CQRS principles to maintain a clear separation between domain logic, application services, interfaces, and infrastructure.

## Authorship

- **Author:** Ingrid Melani Medina Medina
- **Student Code:** `U202213185
- **NRC:** `7747

## Technologies

- **Java:** 27
- **Framework:** Spring Boot 4.2.0
- **Persistence:** Spring Data JPA
- **Database:** MySQL
- **Database Schema:** `coldchain_storage_os`
- **Build Tool:** Maven
- **Code Generation:** Lombok
- **API Documentation:** OpenAPI / Swagger UI

## Architecture

The application follows Domain-Driven Design and Layered Architecture principles.

The project is organized into the following main modules:

### Shared Module

Contains reusable components and common domain concepts shared across the application.

- **Domain:** Shared value objects, including `StorageCapacity`.
- **Infrastructure:** Common persistence configurations and physical naming strategies.
- **Other shared components:** Reusable results, errors, and supporting utilities.

### Storage Bounded Context

Responsible for managing cold rooms and storage bookings.

The bounded context contains two independent aggregates:

**ColdRoom**
- Represents a cold storage room.
- Maintains its available storage capacity.
- Controls the occupancy of its exclusive reception point.
- Calculates its availability status dynamically.

**StorageBooking**
- Represents a customer's storage reservation.
- Maintains the requested capacity, booking status, and request timestamp.
- Starts with the `PENDING` status.

### Layered Organization

Each bounded context follows these architectural layers:

- **Domain:** Aggregates, entities, value objects, domain services, and repository contracts.
- **Application:** Use cases, command handling, event handling, and application services.
- **Interfaces:** REST resources, request/response DTOs, and assemblers.
- **Infrastructure:** Persistence entities, JPA repositories, repository adapters, and database configurations.

## Domain Rules

The application enforces the following business rules:

### Cold Room

- Each cold room must have a unique room code.
- Available capacity cannot be negative.
- Supported capacity units are `KG` and `TON`.
- Each cold room has only one exclusive reception point.
- A cold room is considered `AVAILABLE` only when its available capacity is greater than zero and its `activeBookingId` is null.
- Otherwise, its status is `UNAVAILABLE`.

### Storage Booking

- Each booking must reference an existing cold room.
- Customer codes must follow the required format: three uppercase letters followed by three digits (e.g., `CLI782`).
- Requested capacity must be strictly positive.
- Requested capacity must use the same unit configured for the cold room.
- Requested capacity cannot exceed the available capacity.
- The initial booking status is `PENDING`.
- Future request timestamps are not allowed.
- Rejected booking requests are not persisted.

### Booking Processing

When a valid booking is registered:

1. The system validates the associated cold room.
2. It verifies the room's eligibility, capacity unit, and available capacity.
3. It persists the storage booking.
4. After obtaining the generated booking ID, it publishes a `StorageBookingCreatedEvent`.
5. A synchronous event handler revalidates the cold room and updates its available capacity.
6. The booking registration and cold room update are committed within a single transaction.

Optimistic locking using `@Version` ensures data consistency when multiple requests attempt to reserve the same cold room concurrently.

## API Endpoints

The API exposes the following endpoints:

### Cold Rooms

**Retrieve all cold rooms**

`GET /api/v1/cold-rooms`

Returns all registered cold rooms, including their available capacity, active booking identifier, and calculated room status.

**Successful Response:** `200 OK`

### Storage Bookings

**Register a storage booking**

`POST /api/v1/storage-bookings`

Registers a new storage reservation.


## Database

The application uses MySQL as its relational database management system.

**Database Schema:** `coldchain_storage_os`


## Internationalization

The application supports two languages according to the HTTP `Accept-Language` header:

- English (`en`, `en-US`) – Default language.
- Spanish (`es`, `es-PE`).

Validation and error messages are provided in the corresponding language.

## API Documentation

The REST API is documented using OpenAPI specifications.

The documentation describes the available operations, request structures, response formats, and possible HTTP status codes.

## License

This project was developed for academic purposes as part of the Open Source course at Universidad Peruana de Ciencias Aplicadas (UPC).
