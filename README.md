# UrbanGlide Mobility 🚗

**UrbanGlide Mobility** is a backend-based ride booking and management system built using **Spring Boot and Microservices Architecture**.

The system allows users to book rides, manage drivers, track ride status, and handle payments using a **mock payment system**.

## Features

* User registration and JWT-based login
* Ride booking and ride status tracking
* Driver registration and availability management
* Driver assignment for rides
* Mock payment processing
* Service discovery using Eureka
* API Gateway for routing requests
* Inter-service communication using OpenFeign
* Load balancing
* PostgreSQL database hosted on Railway
* Swagger UI for API documentation and testing

## Architecture

```text
                 Client
                   |
             API Gateway
                   |
        +----------+----------+
        |          |          |
       Auth       Ride      Driver
     Service    Service    Service
                   |
                   |
              Payment
              Service

            Eureka Server
          Service Discovery

             PostgreSQL
              Railway
```

## Microservices

| Service         | Port | Purpose                 |
| --------------- | ---: | ----------------------- |
| Eureka Server   | 8761 | Service discovery       |
| API Gateway     | 8080 | Request routing         |
| Auth Service    | 8081 | Authentication & JWT    |
| Ride Service    | 8082 | Ride booking & tracking |
| Driver Service  | 8083 | Driver management       |
| Payment Service | 8084 | Mock payments           |

## Main Technologies

* Java
* Spring Boot
* Spring Cloud
* Spring Security
* JWT
* Netflix Eureka
* Spring Cloud Gateway
* OpenFeign
* Spring Cloud LoadBalancer
* PostgreSQL
* Railway
* Swagger UI
* JUnit & Mockito
* Maven

## Database

The project uses **PostgreSQL**, hosted online using **Railway**.

Main entities:

* **User**
* **Ride**
* **Driver**
* **Payment**

## Payment

The Payment Service uses **mock payment processing** for this project.

No real payment gateway such as Razorpay, Stripe, or PayPal is integrated.

Example payment flow:

```text
Ride Completed
      ↓
Payment Service
      ↓
Mock Payment
      ↓
SUCCESS / FAILED
```

## API Testing

APIs can be tested using **Swagger UI**.

After starting a service, open:

```text
http://localhost:<PORT>/swagger-ui/index.html
```

For example:

```text
http://localhost:8082/swagger-ui/index.html
```

JWT-protected APIs can also be tested by using the **Authorize** button in Swagger UI.

## How to Run

Make sure Java, Maven, and PostgreSQL configuration are available.

Start the services in this order:

```text
1. Eureka Server
2. Auth Service
3. Driver Service
4. Ride Service
5. Payment Service
6. API Gateway
```

Then access the application through:

```text
http://localhost:8080
```

Eureka Dashboard:

```text
http://localhost:8761
```

## Project Flow

```text
User Login
    ↓
Create Ride
    ↓
Find Available Driver
    ↓
Assign Driver
    ↓
Ride Started
    ↓
Ride Completed
    ↓
Mock Payment
```

## Future Enhancements

* Real-time driver location tracking
* Notifications
* Ride ratings and reviews
* Redis caching
* Kafka/RabbitMQ integration
* Real payment gateway integration

## Project Status

🚧 **Currently under development**

Built as an academic project to demonstrate **Spring Boot Microservices, REST APIs, JWT Authentication, Service Discovery, and Inter-Service Communication**.
