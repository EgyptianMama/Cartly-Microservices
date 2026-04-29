# 🛍️ Cartly Microservice

A production-grade e-commerce platform built with **Spring Boot 4.0.6**, **Spring Cloud 2025.1.0**, and **Java 21**.

## 🏗️ Architecture

```
                    ┌──────────────┐
                    │   Grafana    │ :3000
                    │  Dashboard   │
                    └──────┬───────┘
                           │
                    ┌──────┴───────┐
                    │  Prometheus  │ :9090
                    └──────┬───────┘
                           │ scrapes
           ┌───────────────┼───────────────┐
           │               │               │
    ┌──────┴──────┐ ┌──────┴──────┐ ┌──────┴──────┐
    │API Gateway  │ │   Eureka    │ │Config Server│
    │   :8080     │ │   :8761     │ │   :8888     │
    └──────┬──────┘ └─────────────┘ └─────────────┘
           │ routes to
    ┌──────┼──────┬──────┬──────┬──────┬──────┐
    │      │      │      │      │      │      │
 Stock  Payment Order  User   Cart  Notif  Frontend
 :8081  :8082   :8087  :8083  :8085 :8086   :8084
    │      │      │      │      │      │
    └──────┴──────┴──────┴──────┴──────┘
           │           │           │
        MySQL       Redis       Kafka
        :3306       :6379       :9092
```

## 📦 Services

| Service | Port | Description |
|---|---|---|
| **ServiceRegistry** | 8761 | Eureka Server for service discovery |
| **ConfigServer** | 8888 | Centralized configuration (native filesystem) |
| **APIGateway** | 8080 | Spring Cloud Gateway with Okta OAuth2, Resilience4j |
| **StockService** | 8081 | Stock inventory management with Redis caching |
| **PaymentService** | 8082 | Payment processing with Kafka events |
| **UserService** | 8083 | User management with PDF generation |
| **FrontendService** | 8084 | Thymeleaf-based frontend with Kafka producer |
| **CartService** | 8085 | Shopping cart with Redis caching + OpenFeign |
| **NotificationService** | 8086 | Kafka-driven email notifications with DLQ |
| **OrderService** | 8087 | Order management with OpenFeign + Kafka |

## 🛠️ Tech Stack

- **Java 21** + **Spring Boot 4.0.6** + **Spring Cloud 2025.1.0**
- **Spring Cloud Gateway** (API Gateway)
- **Netflix Eureka** (Service Discovery)
- **Spring Cloud Config** (Centralized Config - Native)
- **Apache Kafka** (Event-Driven Messaging)
- **Redis** (Caching for Cart and Stock)
- **MySQL 8.0** (Database per service)
- **Okta** (OAuth2/JWT Security)
- **Resilience4j** (Circuit Breaker)
- **OpenFeign** (Inter-service communication)
- **Prometheus + Grafana** (Monitoring and Dashboards)
- **Docker + Docker Compose** (Containerization)

## 🚀 Quick Start

### Prerequisites
- Docker and Docker Compose
- JDK 21 (for local development)

### Run with Docker Compose
```bash
cd Cartly
docker-compose up -d
docker-compose ps
docker-compose logs -f api-gateway
```

### Run Locally (Development)
```bash
# 1. Start infrastructure
docker-compose up -d mysql redis zookeeper kafka

# 2. Start Spring Cloud infra (in order)
cd ServiceRegistry && mvn spring-boot:run
cd ConfigServer && mvn spring-boot:run

# 3. Start business services
cd StockService && mvn spring-boot:run
cd PaymentService && mvn spring-boot:run
cd OrderService && mvn spring-boot:run
cd UserService && mvn spring-boot:run
cd CartService && mvn spring-boot:run
cd NotificationService && mvn spring-boot:run
cd FrontendService && mvn spring-boot:run

# 4. Start gateway
cd APIGateway && mvn spring-boot:run
```

## 📊 Monitoring

| Tool | URL | Credentials |
|---|---|---|
| Eureka Dashboard | http://localhost:8761 | - |
| Prometheus | http://localhost:9090 | - |
| Grafana | http://localhost:3000 | admin / admin |

## 🗃️ Package Structure

Every service follows a strict layered architecture:
```
com.project.<ServiceName>
├── controller/          # REST endpoints only
├── service/             # Service interfaces
│   └── impl/            # Service implementations
├── repository/          # JPA repositories
├── model/
│   ├── entity/          # JPA entities
│   ├── dto/             # Data transfer objects
│   └── mapper/          # Entity-DTO mappers
├── config/              # Configuration classes
├── exception/           # GlobalExceptionHandler + custom exceptions
├── kafka/
│   ├── consumer/        # Kafka consumers
│   └── producer/        # Kafka producers
├── external/
│   └── client/          # Feign clients
├── constants/           # Constants
└── utils/               # Utility classes
```

## 🔧 Configuration

All environment variables are defined in `.env`:

| Variable | Description | Default |
|---|---|---|
| `DB_HOST` | MySQL hostname | localhost |
| `DB_USERNAME` | MySQL username | root |
| `DB_PASSWORD` | MySQL password | root |
| `REDIS_HOST` | Redis hostname | localhost |
| `KAFKA_BOOTSTRAP_SERVERS` | Kafka broker | localhost:9092 |
| `CONFIG_SERVER_HOST` | Config Server hostname | localhost |

## 📬 Kafka Topics

| Topic | Producer | Consumer |
|---|---|---|
| `order-placed` | OrderService | NotificationService |
| `order-shipped` | OrderService | NotificationService |
| `payment-success` | PaymentService | NotificationService |
| `payment-failed` | PaymentService | NotificationService |
| `notification-dlt` | NotificationService (DLQ) | - |
| `User-Journey` | FrontendService | UserService |
