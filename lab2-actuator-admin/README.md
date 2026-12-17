# Lab 2: Spring Boot Actuator and Spring Boot Admin Server

| | |
|---|---|
| **Name** | Kalkidan Asdesach |
| **ID** | UGR/5481/16 |
| **Stream** | Software Engineering, 4th Year |
| **Course** | Enterprise Application Development |

## Description

This lab monitors a Spring Boot microservice in two ways:

1. **Spring Boot Actuator** adds ready-made endpoints (health, info, metrics, beans) to the Order Service.
2. **Spring Boot Admin** is a separate server that shows those endpoints in a web dashboard. The Order Service registers with it as a client.

The Order Service is a REST API that stores orders in MongoDB.

## Projects

| Project | Port | Purpose |
|---|---|---|
| `OrderService` | 8081 | Orders REST API (MongoDB), Actuator, Admin client |
| `admin-server` | 8888 | Spring Boot Admin dashboard |

## Order Service API

| Method | URL | Description |
|---|---|---|
| POST | `/api/orders` | Create an order |
| GET | `/api/orders/allorders` | List all orders |
| GET | `/api/orders/customer/{customerId}` | Orders of one customer |
| PUT | `/api/orders/{id}` | Update an order |
| DELETE | `/api/orders/{id}` | Delete an order |

## Actuator endpoints

| URL | Shows |
|---|---|
| `/actuator` | All exposed endpoints |
| `/actuator/health` | Health status (disk space, MongoDB, ping) |
| `/actuator/info` | App info from `info.*` properties |
| `/actuator/beans` | All Spring beans |
| `/actuator/metrics` | Available metrics |

## How to run

1. Install JDK 17 and start MongoDB on `localhost:27017`.
2. Open the `lab2-actuator-admin` folder in IntelliJ IDEA and let Maven load.
3. Run `AdminServerApplication` first (port 8888), then `OrderServiceApplication` (port 8081).
4. Open http://localhost:8888. OrderService should show as UP.

## Notes

- `management.endpoints.web.exposure.include=*` exposes every Actuator endpoint. This is fine for a lab but should be restricted and secured in a real application.
- Spring Boot Admin is for monitoring only. It does not do service discovery like Eureka.
