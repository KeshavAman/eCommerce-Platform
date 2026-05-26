# eCommerce Microservices Platform

A scalable backend-focused eCommerce application built using Java Spring Boot microservices architecture. The project demonstrates distributed system design, RESTful API development, database integration, and containerized deployment using Docker.

---

## Tech Stack

* Java
* Spring Boot
* Spring Cloud
* Spring Data JPA
* PostgreSQL
* Docker & Docker Compose
* REST APIs
* Maven

---

## Features

* Microservices-based architecture
* Product management service
* User management service
* Order management service
* Cart management functionality
* RESTful API communication
* PostgreSQL database integration
* Dockerized services for easy deployment
* Layered backend architecture
* Exception handling and DTO-based design

---

## Project Architecture

```text
Client
   |
API Gateway
   |
------------------------------------------------
|              |              |                |
User Service  Product Service Order Service  Cart Service
```

---

## Folder Structure

```text
project-root/
│
├── api-gateway/
├── user-service/
├── product-service/
├── order-service/
├── cart-service/
├── docker-compose.yml
└── README.md
```

---

## API Endpoints

### User Service

| Method | Endpoint           | Description      |
| ------ | ------------------ | ---------------- |
| POST   | /api/users         | Create a user    |
| PUT    | /api/users/{id}    | Update a user    |
| GET    | /api/users/{id}    | Get a user by id |
| GET    | /api/users         | Get users        |

### Product Service

| Method | Endpoint           | Description      |
| ------ | ------------------ | ---------------- |
| GET    | /api/products      | Get all products |
| POST   | /api/products      | Add a product    |
| PUT    | /api/products/{id} | Update product   |
| DELETE | /api/products/{id} | Delete product   |

### Order Service

| Method | Endpoint         | Description       |
| ------ | ---------------- | ----------------- |
| POST   | /api/orders      | Place an order    |
| GET    | /api/orders/{id} | Get order details |

---

## Future Improvements

* JWT Authentication & Authorization
* Kafka-based asynchronous communication
* Redis caching
* Kubernetes deployment
* CI/CD pipeline integration
* Monitoring with Prometheus & Grafana
* Centralized logging and distributed tracing

---

## Learning Outcomes

Through this project, I learned:

* Microservices architecture fundamentals
* REST API development using Spring Boot
* Database design with PostgreSQL
* Service decomposition and modular design
* Docker containerization and deployment workflows
* Backend scalability and distributed systems concepts

---

## Author

Developed by Keshav
