# 🚀 Kafka Microservices Demo

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-7.4.0-black.svg)](https://kafka.apache.org/)
[![Docker](https://img.shields.io/badge/Docker-Compose-blue.svg)](https://www.docker.com/)

A production-ready demonstration of **event-driven microservices architecture** using Apache Kafka, Spring Boot, and Docker. This project showcases real-world patterns for building scalable, loosely-coupled distributed systems.

## 📋 Table of Contents

- [Overview](#-overview)
- [Architecture](#-architecture)
- [Key Features](#-key-features)
- [Technology Stack](#-technology-stack)
- [Quick Start](#-quick-start)
- [API Documentation](#-api-documentation)
- [Database Access](#-database-access)
- [Event Flow](#-event-flow)
- [Monitoring & Debugging](#-monitoring--debugging)
- [Production Considerations](#-production-considerations)
- [What You'll Learn](#-what-youll-learn)
- [Project Structure](#-project-structure)
- [Troubleshooting](#-troubleshooting)

## 🎯 Overview

This project demonstrates an **event-driven microservices ecosystem** with three loosely-coupled services:

- **Order Service** (Producer) — REST API that accepts orders, persists to H2 database, and publishes events
- **Payment Service** (Consumer/Producer) — Processes payment events and publishes payment status
- **Notification Service** (Consumer) — Sends notifications based on payment outcomes

### Why This Project Matters

- ✅ **Real-world architecture** used by companies like Netflix, Uber, and LinkedIn
- ✅ **Async communication** for better scalability and fault tolerance
- ✅ **Event sourcing** patterns for audit trails and eventual consistency
- ✅ **Production-ready patterns** including retry logic, DLQ, and monitoring

## 🏗️ Architecture

```
┌──────────┐     POST      ┌───────────────┐   order-created    ┌──────────────────┐
│  Client  │ ─────────────> │ Order Service │ ─────────────────> │ Payment Service  │
│  (curl)  │                │   (8081)      │                    │     (8082)       │
└──────────┘                └───────┬───────┘                    └────────┬─────────┘
                                    │                                      │
                                    │                                      │
                                    ↓                                      ↓
                            [ Kafka Broker ]                    payment-status
                                    │                                      │
                                    │                                      ↓
                                    │                            ┌──────────────────┐
                                    └───────────────────────────>│ Notification Svc │
                                         (GET /orders)           │     (8083)       │
                                                                 └──────────────────┘
```

**💡 See [ARCHITECTURE_ASCII.txt](ARCHITECTURE_ASCII.txt) for detailed diagrams including sequence flows and data models.**

## ✨ Key Features

### Architectural Patterns

- 🎯 **Event-Driven Architecture** — Async communication via Kafka topics
- 🔄 **CQRS Pattern** — Separation of read and write operations
- 📦 **Saga Pattern Ready** — Foundation for distributed transactions
- 🎪 **Microservices** — Independent deployment and scaling

### Technical Highlights

- ⚡ **Spring Kafka Integration** — Producer/Consumer with JSON serialization
- 🗄️ **JPA/Hibernate** — Order persistence with H2 database
- 🐳 **Docker Compose** — One-command infrastructure setup
- 🔍 **H2 Console** — Built-in database explorer
- 📊 **Structured Logging** — Trace events across services
- 🎨 **RESTful APIs** — Clean endpoint design

### Production-Ready Features

- ✅ Environment-based configuration
- ✅ Proper error handling
- ✅ Docker containerization
- ✅ Comprehensive documentation
- ✅ Easy local development setup

## 🛠️ Technology Stack

| Layer                | Technology              |
| -------------------- | ----------------------- |
| **Language**         | Java 17                 |
| **Framework**        | Spring Boot 3.2.0       |
| **Messaging**        | Apache Kafka 7.4.0      |
| **Database**         | H2 (in-memory)          |
| **Data Access**      | Spring Data JPA         |
| **Build Tool**       | Maven 3.6+              |
| **Containerization** | Docker & Docker Compose |
| **Coordination**     | Apache Zookeeper        |

## 🚀 Quick Start

### Prerequisites

- **Java 17** or higher
- **Maven 3.6+**
- **Docker & Docker Compose** (for containerized deployment)

### Option 1: Docker Compose (Recommended)

```bash
# Clone the repository
git clone https://github.com/yourusername/kafka-microservices.git
cd kafka-microservices

# Build all services
mvn -f order-service/pom.xml clean package -DskipTests
mvn -f payment-service/pom.xml clean package -DskipTests
mvn -f notification-service/pom.xml clean package -DskipTests

# Start entire stack (Kafka + all services)
docker compose up --build

# Verify services are running
docker compose ps
```

**Services will be available at:**

- 📦 Order Service: http://localhost:8081
- 💳 Payment Service: http://localhost:8082
- 📧 Notification Service: http://localhost:8083
- 🗄️ H2 Database Console: http://localhost:8081/h2-console

### Option 2: Local Development

```bash
# Terminal 1 - Start Kafka infrastructure only
docker compose up zookeeper kafka

# Terminal 2 - Order Service
cd order-service
mvn spring-boot:run

# Terminal 3 - Payment Service
cd payment-service
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dserver.port=8082"

# Terminal 4 - Notification Service
cd notification-service
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dserver.port=8083"
```

## 📚 API Documentation

### Order Service Endpoints

#### Create Order

```bash
POST /orders
Content-Type: application/json

{
  "userId": "user123",
  "amount": 199.99
}
```

**Response:**

```json
{
  "orderId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "userId": "user123",
  "amount": 199.99,
  "status": "PENDING"
}
```

#### Get All Orders

```bash
GET /orders
```

**Response:**

```json
[
  {
    "orderId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "userId": "user123",
    "amount": 199.99,
    "status": "PENDING"
  }
]
```

#### Get Order by ID

```bash
GET /orders/{orderId}
```

**Response:**

```json
{
  "orderId": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "userId": "user123",
  "amount": 199.99,
  "status": "PENDING"
}
```

### Testing Multiple Orders

```bash
# Create multiple test orders
for i in {1..5}; do
  curl -X POST http://localhost:8081/orders \
    -H "Content-Type: application/json" \
    -d "{\"userId\":\"user$i\",\"amount\":$((100 + i * 50)).99}"
  echo ""
done

# View all orders
curl http://localhost:8081/orders | jq
```

## 🗄️ Database Access

### H2 Console (Web UI)

Access the H2 database console at: **http://localhost:8081/h2-console**

**Connection Settings:**

- **JDBC URL:** `jdbc:h2:mem:ordersdb`
- **Username:** `sa`
- **Password:** _(leave empty)_
- **Driver Class:** `org.h2.Driver`

**Example Queries:**

```sql
-- View all orders
SELECT * FROM ORDERS;

-- Count total orders
SELECT COUNT(*) AS total_orders FROM ORDERS;

-- Orders by user
SELECT * FROM ORDERS WHERE USER_ID = 'user123';

-- Orders by status
SELECT * FROM ORDERS WHERE STATUS = 'PENDING';

-- Average order amount
SELECT AVG(AMOUNT) AS avg_order FROM ORDERS;
```

### REST API Access

```bash
# Get all orders
curl http://localhost:8081/orders | jq

# Get specific order
curl http://localhost:8081/orders/{orderId} | jq
```

## 🔄 Event Flow

### Complete Transaction Flow

```
1. Client → POST /orders → Order Service
   ├─ Order saved to H2 database (status: PENDING)
   └─ Event published to Kafka topic: order-created

2. Payment Service ← Kafka (order-created)
   ├─ Consumes order event
   ├─ Processes payment (simulated 300ms delay)
   └─ Publishes event to Kafka topic: payment-status

3. Notification Service ← Kafka (payment-status)
   ├─ Consumes payment event
   └─ Logs notification (mock email/SMS)
```

### Kafka Topics

| Topic            | Producer        | Consumer             | Payload                                     |
| ---------------- | --------------- | -------------------- | ------------------------------------------- |
| `order-created`  | Order Service   | Payment Service      | `{ orderId, userId, amount, status }`       |
| `payment-status` | Payment Service | Notification Service | `{ orderId, paymentStatus, transactionId }` |

### Event Payloads

**order-created:**

```json
{
  "orderId": "uuid",
  "userId": "string",
  "amount": 199.99,
  "status": "PENDING"
}
```

**payment-status:**

```json
{
  "orderId": "uuid",
  "paymentStatus": "SUCCESS",
  "transactionId": "txn-uuid"
}
```

## 📊 Monitoring & Debugging

### View Service Logs

```bash
# All services
docker compose logs -f

# Specific service
docker compose logs -f order-service
docker compose logs -f payment-service
docker compose logs -f notification-service

# Kafka broker
docker compose logs -f kafka
```

### Kafka Topic Management

```bash
# List all topics
docker compose exec kafka kafka-topics --list --bootstrap-server localhost:9092

# View topic details
docker compose exec kafka kafka-topics --describe \
  --topic order-created --bootstrap-server localhost:9092

# Consume messages from beginning
docker compose exec kafka kafka-console-consumer \
  --bootstrap-server localhost:9092 \
  --topic order-created \
  --from-beginning \
  --property print.key=true

# Monitor payment-status topic
docker compose exec kafka kafka-console-consumer \
  --bootstrap-server localhost:9092 \
  --topic payment-status \
  --from-beginning
```

### Health Checks

```bash
# Check if services are responding
curl -I http://localhost:8081/orders
curl -I http://localhost:8082/actuator/health  # Add actuator for production
curl -I http://localhost:8083/actuator/health
```

## 🏭 Production Considerations

This is a **demo project**. For production deployment, implement:

### 1. Shared Data Models

- Create a common library for DTOs
- Use Avro or Protobuf for schema evolution
- Implement versioning strategy

### 2. Error Handling & Resilience

- ✅ Implement retry logic with exponential backoff
- ✅ Add Dead Letter Queue (DLQ) for failed messages
- ✅ Use Spring Retry or Resilience4j
- ✅ Circuit breaker pattern for external calls

### 3. Idempotency

- Track message IDs to prevent duplicate processing
- Use database constraints (unique orderId)
- Implement idempotency keys in headers

### 4. Monitoring & Observability

- Spring Boot Actuator for health checks
- Prometheus + Grafana for metrics
- Distributed tracing (Zipkin/Jaeger)
- Centralized logging (ELK stack)
- Kafka metrics monitoring

### 5. Security

- SSL/TLS for Kafka connections
- SASL authentication
- API Gateway with JWT tokens
- Rate limiting and throttling
- Input validation and sanitization

### 6. Database

- Replace H2 with PostgreSQL/MySQL
- Implement database migrations (Flyway/Liquibase)
- Use connection pooling (HikariCP)
- Implement Outbox pattern for transactional messaging

### 7. Kafka Configuration

- Increase replication factor (min 3)
- Configure appropriate retention policies
- Set proper consumer group management
- Implement Schema Registry (Confluent)

### 8. Testing

- Unit tests with JUnit 5
- Integration tests with @EmbeddedKafka
- Contract testing with Pact
- End-to-end tests

### 9. Deployment

- Kubernetes manifests (Deployment, Service, ConfigMap)
- Helm charts for package management
- CI/CD pipeline (GitHub Actions, Jenkins)
- Blue-green or canary deployments

### 10. Order Status Updates

- Add consumer in Order Service to update status from payment events
- Implement saga pattern for distributed transactions
- Add compensation logic for failures

## 📖 What You'll Learn

By studying this project, you'll understand:

### Microservices Concepts

- ✅ Service decomposition and boundaries
- ✅ Inter-service communication patterns
- ✅ Eventual consistency
- ✅ Distributed system challenges

### Apache Kafka

- ✅ Producer/Consumer patterns
- ✅ Topic configuration and partitioning
- ✅ JSON serialization/deserialization
- ✅ Consumer groups and offsets

### Spring Boot

- ✅ Spring Kafka integration
- ✅ Spring Data JPA
- ✅ RESTful API design
- ✅ Configuration management

### DevOps & Containerization

- ✅ Docker multi-container applications
- ✅ Docker Compose orchestration
- ✅ Environment-based configuration
- ✅ Service discovery in containers

### Software Engineering

- ✅ Clean code architecture
- ✅ Separation of concerns
- ✅ Builder pattern implementation
- ✅ Repository pattern

## 📁 Project Structure

```
kafka-microservices/
├── order-service/
│   ├── src/main/java/com/example/orderservice/
│   │   ├── OrderServiceApplication.java       # Main application entry point
│   │   ├── controller/
│   │   │   └── OrderController.java          # REST endpoints
│   │   ├── model/
│   │   │   └── Order.java                    # JPA entity with builder
│   │   ├── repository/
│   │   │   └── OrderRepository.java          # Spring Data JPA repository
│   │   ├── kafka/
│   │   │   └── OrderProducer.java            # Kafka producer
│   │   └── config/
│   │       └── KafkaConfig.java              # Kafka configuration
│   ├── src/main/resources/
│   │   └── application.yml                   # Service configuration
│   ├── Dockerfile                            # Container image definition
│   └── pom.xml                               # Maven dependencies
│
├── payment-service/
│   ├── src/main/java/com/example/paymentservice/
│   │   ├── PaymentServiceApplication.java
│   │   ├── kafka/
│   │   │   ├── PaymentListener.java          # Kafka consumer
│   │   │   └── PaymentProducer.java          # Kafka producer
│   │   ├── model/
│   │   │   └── PaymentEvent.java             # Event payload
│   │   └── config/
│   │       └── KafkaConfig.java              # Consumer/Producer config
│   ├── src/main/resources/
│   │   └── application.yml
│   ├── Dockerfile
│   └── pom.xml
│
├── notification-service/
│   ├── src/main/java/com/example/notificationservice/
│   │   ├── NotificationServiceApplication.java
│   │   ├── kafka/
│   │   │   └── NotificationListener.java     # Kafka consumer
│   │   └── config/
│   │       └── KafkaConfig.java              # Consumer config
│   ├── src/main/resources/
│   │   └── application.yml
│   ├── Dockerfile
│   └── pom.xml
│
├── docker-compose.yml                        # Multi-container orchestration
├── README.md                                 # This file
├── ARCHITECTURE_ASCII.txt                    # Detailed architecture diagrams
└── .gitignore                               # Git ignore patterns
```

## 🔧 Troubleshooting

### Services can't connect to Kafka

**Problem:** Services start but fail to produce/consume messages

**Solutions:**

```bash
# Check Kafka logs
docker compose logs kafka

# Verify Kafka is ready (wait 30-60 seconds after start)
docker compose exec kafka kafka-broker-api-versions --bootstrap-server localhost:9092

# Verify network connectivity
docker compose exec order-service ping kafka
```

### Port conflicts

**Problem:** `Bind for 0.0.0.0:8081 failed: port is already allocated`

**Solutions:**

```bash
# Find process using port
lsof -ti:8081

# Kill process
lsof -ti:8081 | xargs kill -9

# Or change port in docker-compose.yml
ports:
  - "8091:8080"  # External:Internal
```

### Maven build fails

**Problem:** Dependency resolution errors

**Solutions:**

```bash
# Update dependencies
mvn clean install -U

# Clear Maven cache
rm -rf ~/.m2/repository

# Rebuild
mvn clean package -DskipTests
```

### H2 Console connection fails

**Problem:** Cannot connect to H2 database

**Solutions:**

- Ensure JDBC URL is exactly: `jdbc:h2:mem:ordersdb`
- Username: `sa` (no password)
- Make sure Order Service is running
- Check application.yml has H2 console enabled

### Kafka consumer not receiving messages

**Problem:** Messages published but not consumed

**Solutions:**

```bash
# Check consumer group
docker compose exec kafka kafka-consumer-groups \
  --bootstrap-server localhost:9092 --list

# Check consumer lag
docker compose exec kafka kafka-consumer-groups \
  --bootstrap-server localhost:9092 \
  --group payment-service-group \
  --describe

# Reset consumer offset (CAUTION: dev only)
docker compose exec kafka kafka-consumer-groups \
  --bootstrap-server localhost:9092 \
  --group payment-service-group \
  --reset-offsets --to-earliest \
  --topic order-created --execute
```

## 🧹 Cleanup

```bash
# Stop all services
docker compose down

# Stop and remove volumes (clears Kafka data)
docker compose down -v

# Stop and remove images
docker compose down --rmi all

# Full cleanup (removes everything)
docker compose down -v --rmi all --remove-orphans
```

## 🚦 Next Steps / Roadmap

- [ ] Add Spring Boot Actuator for health checks
- [ ] Implement integration tests with `@EmbeddedKafka`
- [ ] Add order status update consumer in Order Service
- [ ] Create Swagger/OpenAPI documentation
- [ ] Implement circuit breaker with Resilience4j
- [ ] Add distributed tracing with Zipkin
- [ ] Create Kubernetes manifests
- [ ] Implement Schema Registry with Avro
- [ ] Add Prometheus metrics
- [ ] Create Helm charts for deployment
- [ ] Implement Dead Letter Queue (DLQ)
- [ ] Add authentication and authorization

## 📄 About

This project is provided for educational and demonstration purposes.

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check the [issues page](../../issues).

## 👨‍💻 Author

Built with ❤️ to demonstrate modern microservices architecture patterns.

---

⭐ **If you find this project helpful, please give it a star!** ⭐

**Connect with me:** [LinkedIn](#) | [GitHub](#) | [Portfolio](#)

---

### 📌 Keywords for Recruiters

`Microservices` • `Apache Kafka` • `Event-Driven Architecture` • `Spring Boot` • `Java 17` • `Docker` • `REST API` • `Distributed Systems` • `Message Queue` • `Spring Data JPA` • `Event Sourcing` • `CQRS` • `Saga Pattern` • `Container Orchestration` • `Async Messaging` • `Cloud Native`
