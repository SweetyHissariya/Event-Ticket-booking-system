# 🎟 Ticket Booking System (Microservices Architecture)


## Overview
This project is a microservices-based Ticket Booking System built with Spring Boot, Docker, and Kafka. It demonstrates service discovery, communication between microservices, and database integration.

## Tech Stack
- **Java 17 + Spring Boot**
- **Eureka Server** → Service discovery
- **MySQL** → User & Booking data
- **MongoDB** → Event data
- **Kafka + Zookeeper** → Messaging
- **Docker & Docker Compose**

  ## Architecture

The system uses a microservices architecture:
Eureka Server: Service discovery & registry
User Registration Service: Manages users (MySQL)
Event Service: Manages events & schedules (MongoDB)
Ticket Booking Service: Handles ticket bookings (MySQL)
Kafka + Zookeeper: Messaging between services


## Microservices

| Service                    | Port  | Database | Description                          |
|----------------------------|-------|---------|--------------------------------------|
| Eureka Server              | 8761  | -       | Service registry for discovery       |
| User Registration Service  | 8080  | MySQL   | Manages user accounts & profiles     |
| Event Service              | 8081  | MongoDB | Manages events & schedules           |
| Ticket Booking Service     | 8082  | MySQL   | Handles booking tickets for events   |



## Access Services
- **Eureka Dashboard:** [http://localhost:8761](http://localhost:8761)
- **User Service:** [http://localhost:8080](http://localhost:8080)
- **Event Service:** [http://localhost:8081](http://localhost:8081)
- **Ticket Booking Service:** [http://localhost:8082](http://localhost:8082)

## Build Docker images for all microservices

docker build -t eureka-server ./eureka-server

docker build -t user-registration-service ./user-registration-service

docker build -t event-service ./event-service

docker build -t ticket-booking-service ./ticket-booking-service

## Start all services using Docker Compose

docker-compose up -d


