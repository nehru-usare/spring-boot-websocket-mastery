# Real-Time Platform Mastery

**Learning Guide & Production Reference**

This project is a continuously evolving masterclass in building scalable, distributed, real-time systems using Java 17, Spring Boot 3, and Apache Kafka.

## 🎯 Goal
To build a production-grade real-time platform that handles high-throughput messaging, multimodal events, and resilient distributed state—without treating WebSocket as a "magic box".

We treat **WebSocket** as a raw transport layer and **Kafka** as the authoritative event backbone.

## 🏗️ Architecture Overview

The system is designed as a **Modular Monolith** that can easily be split into microservices. We use strict boundary enforcement to prevent coupling.

```mermaid
graph TD
    Client[Web/Mobile Client] -->|WebSocket Connection| WS[WebSocket Module]
    WS -->|Authentication| Auth[Auth Module]
    WS -->|STOMP Frames| Msg[Messaging Module]
    Msg -->|Domain Events| Kafka{Apache Kafka}
    
    subgraph "Backend Core"
        WS
        Auth
        Msg
        User[User Module]
        Event[Event Module]
    end
    
    Kafka -->|Consumes Events| Event
    Event -->|Updates State| User
```

## 🧩 Module Responsibilities

| Module | Responsibility | Rules |
|--------|----------------|-------|
| `websocket` | **Transport Layer**. Handles connections, sessions, and raw frames. | ❌ NO Business Logic. |
| `messaging` | **Message Routing**. Routes STOMP destinations to handlers. | ❌ NO Database Access. |
| `auth` | **Security**. JWT issuing and validation. | ✅ Stateless Only. |
| `event` | **Event Bus**. Kafka Producers/Consumers. | ✅ The "Source of Truth". |
| `user` | **Domain Logic**. User profiles, persistence. | ✅ Standard REST/JPA. |
| `common` | **Shared Utils**. DTOs, Exceptions, Constants. | ❌ NO Bean Logic. |
| `application`| **Bootstrap**. Spring Boot entry point. | ✅ Wiring Only. |

## 🚀 How to Run

### Prerequisities
- Java 17+
- Docker & Docker Compose
- Maven 3.8+

### Build
```bash
mvn clean install
```

### Start Infrastructure
```bash
cd docker
docker-compose up -d
```
(Starts Kafka on 9092 and Redis on 6379)

### Run Application
```bash
cd application
mvn spring-boot:run
```

## 🧪 Verification
See the detailed [Verification & Usage Guide](docs/verification-guide.md) for step-by-step instructions on:
1.  **Logging In** (Getting a JWT via Postman).
2.  **Connecting** (WebSocket Handshake).
3.  **Chatting** (STOMP frames).
4.  **Verifying Presence** (Redis).
