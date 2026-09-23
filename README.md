# UrbanGlide Mobility 🚗

**UrbanGlide Mobility** is a real-time ride-hailing backend built with **Spring Boot Microservices**. It lets a passenger request a ride, matches them with an available driver, tracks the ride through its lifecycle, and settles a (mocked) fare payment — all behind a single API Gateway, with services discovering each other through Eureka.

Built as an academic Software Development Project (SDP) to demonstrate microservices architecture, JWT authentication, service discovery, client-side load balancing, and REST API design.

---

## Features

- User registration and **JWT-based login** (BCrypt password hashing + signed HS256 JWTs)
- Ride booking, status tracking, and cancellation
- Driver registration and availability management
- Mock payment processing on ride completion
- Service discovery via **Netflix Eureka**
- Centralized routing through **Spring Cloud API Gateway**
- Client-side **load balancing** (`lb://` service URIs)
- PostgreSQL database hosted on **Railway**
- **Swagger UI** on every service for interactive API testing

---

## Architecture

```text
                  Client (Postman / Swagger / Browser)
                                |
                        API Gateway (8080)
             Spring Cloud Gateway (WebMVC) + Load Balancer
                                |
     +-------------+------------+-------------+-------------+
     |             |                          |             |
Auth Service   Ride Service              Driver Service  Payment Service
   (8081)         (8082)                     (8083)          (8084)
     \             |                          |             /
      \____________|__________________________|____________/
                                |
                     Eureka Server (8761)
                  Service Registry & Discovery
                                |
                PostgreSQL Database (Railway-hosted)
```

Every service registers itself with Eureka under its `spring.application.name`. The Gateway resolves each route to that logical name (e.g. `lb://RIDE-SERVICE`) instead of a hardcoded host:port, so Spring Cloud LoadBalancer can spread traffic across multiple instances automatically.

---

## Microservices

| Service          | Port | Responsibility                                             |
|-------------------|-----:|--------------------------------------------------------------|
| Eureka Server     | 8761 | Service registry / discovery                                |
| API Gateway       | 8080 | Single entry point; routes requests to the right service     |
| Auth Service      | 8081 | Registration, login, BCrypt hashing, JWT issuance            |
| Ride Service      | 8082 | Ride booking, status updates, cancellation                   |
| Driver Service    | 8083 | Driver registration, availability, listing available drivers |
| Payment Service   | 8084 | Mock fare payment processing                                 |

---

## API Gateway Routes

All requests can go through `http://localhost:8080` and get routed by path:

| Path pattern         | Routed to        |
|-----------------------|-------------------|
| `/auth/**`            | `lb://AUTH-SERVICE`    |
| `/api/rides/**`       | `lb://RIDE-SERVICE`    |
| `/api/drivers/**`     | `lb://DRIVER-SERVICE`  |
| `/api/payments/**`    | `lb://PAYMENT-SERVICE` |

---

## API Reference

### Auth Service — `/auth`
| Method | Endpoint          | Description                                   |
|--------|-------------------|------------------------------------------------|
| POST   | `/auth/register`  | Register a user (fullname, email, password, role) |
| POST   | `/auth/login`     | Verify credentials, return a signed JWT (HS256) on success |

### Ride Service — `/api/rides`
| Method | Endpoint                     | Description                          |
|--------|-------------------------------|----------------------------------------|
| POST   | `/api/rides`                  | Create a ride request (`status = REQUESTED`) |
| GET    | `/api/rides/{rideId}`         | Get ride details by ID                 |
| PUT    | `/api/rides/{rideId}/status`  | Update ride status (e.g. `ACCEPTED`, `ONGOING`, `COMPLETED`) |
| PUT    | `/api/rides/{rideId}/cancel`  | Cancel a ride (`status = CANCELLED`)   |

### Driver Service — `/api/drivers`
| Method | Endpoint                            | Description                     |
|--------|---------------------------------------|------------------------------------|
| POST   | `/api/drivers`                        | Register a new driver             |
| GET    | `/api/drivers`                        | List all drivers                  |
| GET    | `/api/drivers/available`              | List drivers currently available  |
| GET    | `/api/drivers/{driverId}`             | Get a driver by ID                |
| PUT    | `/api/drivers/{driverId}/availability`| Update a driver's availability    |

### Payment Service — `/api/payments`
| Method | Endpoint                        | Description                        |
|--------|-----------------------------------|---------------------------------------|
| POST   | `/api/payments`                   | Process a (mock) payment for a ride  |
| GET    | `/api/payments/{paymentId}`       | Get a payment by ID                  |
| GET    | `/api/payments/ride/{rideId}`     | Get the payment for a given ride     |

---

## Database Design

PostgreSQL (hosted on Railway), with `spring.jpa.hibernate.ddl-auto=update` auto-creating/updating tables from the JPA entities. Each service owns its own tables (database-per-service pattern).

**users** (Auth Service): `id`, `fullname`, `email` (unique), `password` (BCrypt hash), `role`

**rides** (Ride Service): `ride_id`, `user_id`, `driver_id`, `pickup_location`, `drop_location`, `status`

**drivers** (Driver Service): `driver_id`, `name`, `vehicle_details`, `availability`

**payments** (Payment Service): `payment_id`, `ride_id`, `amount`, `status`

---

## Authentication (JWT)

- Passwords are hashed with `BCryptPasswordEncoder` before being stored — never stored in plain text.
- On successful login, Auth Service builds a `JwtClaimsSet` (`subject` = email, `role` claim, `issuedAt`, `expiresAt` = +1 hour) and signs it with **HS256** using a `JwtEncoder` backed by a symmetric secret key (`jwt.secret` in `application.properties`), via Spring Security's OAuth2 JOSE support (`spring-security-oauth2-jose`).
- A `JwtDecoder` bean (also HS256, same secret) is configured and ready to validate tokens.
- **Not yet wired up:** there is currently no filter that reads the `Authorization: Bearer <token>` header on incoming requests and enforces it — `SecurityConfig` currently `permitAll()`s every request. This is a natural next step (`.oauth2ResourceServer(oauth2 -> oauth2.jwt(...))` using the existing `JwtDecoder` bean) to actually protect endpoints.

---

## Inter-Service Communication

`spring-cloud-starter-openfeign` is on the classpath and `@EnableFeignClients` is enabled in Ride Service, so the project is set up for Ride Service to call Driver Service and Payment Service directly via Eureka-resolved, load-balanced HTTP calls. No `@FeignClient` interfaces have been written yet, so today the ride → driver → payment sequence (assigning a driver, triggering payment) is driven by the caller (e.g. via Postman/Swagger) rather than automatically chained inside Ride Service.

---

## Technology Stack

- **Language / Framework:** Java, Spring Boot
- **Microservices:** Spring Cloud
- **Service Discovery:** Netflix Eureka
- **API Gateway:** Spring Cloud Gateway (WebMVC)
- **Load Balancing:** Spring Cloud LoadBalancer
- **Inter-service calls:** OpenFeign (scaffolded)
- **Security:** Spring Security, BCrypt, Spring Security OAuth2 JOSE (JWT signing/verification)
- **Persistence:** Spring Data JPA + Hibernate
- **Database:** PostgreSQL (Railway)
- **API Docs:** springdoc-openapi (Swagger UI)
- **Validation:** Jakarta Bean Validation
- **Build:** Maven
- **Testing:** JUnit & Mockito

---

## How to Run

Make sure Java, Maven, and network access to the Railway PostgreSQL instance are available. Set the `DB_PASSWORD` environment variable before starting Auth, Ride, Driver, and Payment services.

Start the services **in this order**:

```text
1. Eureka Server      (8761)
2. Auth Service        (8081)
3. Driver Service      (8083)
4. Ride Service        (8082)
5. Payment Service     (8084)
6. API Gateway         (8080)
```

Then access the application through the Gateway:

```text
http://localhost:8080
```

Eureka Dashboard:

```text
http://localhost:8761
```

Swagger UI (per service, for direct testing):

```text
http://localhost:8081/swagger-ui/index.html   # Auth
http://localhost:8082/swagger-ui/index.html   # Ride
http://localhost:8083/swagger-ui/index.html   # Driver
http://localhost:8084/swagger-ui/index.html   # Payment
```

---

## Project Flow

```text
Register / Login (JWT issued)
        ↓
Create Ride  (status = REQUESTED)
        ↓
Find an Available Driver
        ↓
Assign Driver  (ride status = ACCEPTED, driver availability = false)
        ↓
Ride Ongoing  (status = ONGOING)
        ↓
Ride Completed  (status = COMPLETED)
        ↓
Process Payment  (mock, status = SUCCESS)
```

---

## Known Limitations / Next Steps

- JWTs are issued and signable/verifiable, but **not yet enforced** on protected endpoints (no resource-server filter wired into `SecurityConfig` yet).
- Ride → Driver → Payment orchestration is **not automatic** — no `@FeignClient` interfaces exist yet, even though the dependency and annotation are in place.
- Driver matching is a simple "any driver with `availability = true`" lookup — no location/distance-based matching.
- No automated integration tests beyond the default Spring Boot context-load smoke tests.
- Not containerized yet (no Dockerfile / docker-compose).

---

## Future Enhancements

- Enforce JWT validation on protected routes (resource server filter)
- Wire up Feign clients for automatic Ride → Driver → Payment orchestration
- Real-time driver location tracking
- Push notifications
- Ride ratings and reviews
- Redis caching
- Kafka/RabbitMQ for asynchronous inter-service events
- Real payment gateway integration (Razorpay/Stripe/PayPal)
- Docker / docker-compose for one-command deployment

---

## Project Status

🚧 **Under active development** — built as an academic project to demonstrate Spring Boot microservices, REST APIs, JWT authentication, service discovery, API gateway routing, and inter-service communication.
