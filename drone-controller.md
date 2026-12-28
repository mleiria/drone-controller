# Drone Controller

A Spring Boot application that serves as a telemetry ingestion backend, flight-command gateway, and real-time web monitoring dashboard for an ArduCopter-based drone using MAVLink-structured JSON payloads.

---

## 1. Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language & Runtime** | Java 21 |
| **Framework** | Spring Boot 4.0.2 (`spring-boot-starter-parent`) |
| **Web & API** | Spring Web MVC (`spring-boot-starter-web`, `spring-boot-starter-json`) |
| **Real-Time Messaging** | Spring WebSocket with STOMP & SockJS (`spring-boot-starter-websocket`), RabbitMQ (`spring-boot-starter-amqp`) |
| **Persistence** | Spring Data JPA + H2 In-Memory Database (`jdbc:h2:mem:dronedb`) |
| **View Layer** | JSP + JSTL (`tomcat-embed-jasper`, `jakarta.servlet.jsp.jstl`) |
| **Frontend Libraries** | Bootstrap 5.1.3, jQuery 3.6.0, Chart.js 3.7.0, SockJS 1.0.2, STOMP 2.3.3 (via WebJars) |
| **Observability** | Spring Boot Actuator (`/actuator/health`, `/actuator/metrics`) |
| **Validation & Dev** | `spring-boot-starter-validation`, `spring-boot-devtools` |
| **Build Tool** | Maven (`pt.mleiria:drone:0.0.1-SNAPSHOT`) |

> **Note:** `spring-boot-starter-security` is present in `pom.xml` but currently commented out.

---

## 2. Project Structure

```text
src/
├── main/
│   ├── java/pt/mleiria/drone/
│   │   ├── DroneApplication.java                  # Spring Boot entry point
│   │   ├── ArduCopter.java                        # Outbound MAVLink command service
│   │   ├── ArduCopterController.java              # REST API for drone commands (/api/command)
│   │   ├── RemoteControl.java                     # Command pattern invoker
│   │   ├── config/
│   │   │   ├── RestClientConfig.java              # RestClient bean configured with api.base.url
│   │   │   └── WebSocketConfig.java               # STOMP/SockJS WebSocket broker configuration
│   │   ├── controller/
│   │   │   ├── ViewController.java                # MVC view controller (/coordinates-view)
│   │   │   └── telemetry/
│   │   │       ├── AttitudeController.java        # /api/telemetry/attitude, list & count
│   │   │       ├── CommandAckController.java      # /api/telemetry/command_ack
│   │   │       └── GlobalPositionIntController.java # /api/telemetry/global_position_int
│   │   ├── entity/
│   │   │   ├── AttitudeEntity.java                # JPA entity (table: attitude)
│   │   │   ├── CommandAckEntity.java              # JPA entity (table: command_ack)
│   │   │   ├── GlobalPositionIntEntity.java       # JPA entity (table: global_position_int)
│   │   │   └── LocationEntity.java                # JPA entity (table: location)
│   │   ├── mavlink/dto/
│   │   │   ├── Attitude.java                      # MAVLink ATTITUDE DTO
│   │   │   ├── CommandAck.java                    # MAVLink COMMAND_ACK DTO
│   │   │   ├── DtoType.java                       # Telemetry DTO type enum
│   │   │   ├── GlobalPositionInt.java             # MAVLink GLOBAL_POSITION_INT DTO
│   │   │   ├── GpsCoords.java                     # Record (latitude, longitude, altitude)
│   │   │   ├── LocalPositionNed.java              # MAVLink LOCAL_POSITION_NED DTO
│   │   │   ├── MavLinkCommand.java                # MAVLink command ID enum
│   │   │   ├── MavResult.java                     # MAVLink result code enum
│   │   │   └── NavControllerOutput.java           # MAVLink NAV_CONTROLLER_OUTPUT DTO
│   │   ├── model/
│   │   │   └── Location.java                      # Record (latitude, longitude, altitude, timestamp)
│   │   ├── queue/
│   │   │   └── InternalLocationListener.java      # RabbitMQ @RabbitListener for persisting telemetry
│   │   ├── repository/
│   │   │   ├── AttitudeRepository.java
│   │   │   ├── CommandAckRepository.java
│   │   │   ├── GlobalPositionIntRepository.java
│   │   │   └── LocationRepository.java
│   │   ├── service/
│   │   │   ├── AttitudeService.java / AttitudeServiceImpl.java
│   │   │   ├── CommandAckService.java / CommandAckServiceImpl.java
│   │   │   ├── GlobalPositionIntService.java / GlobalPositionIntServiceImpl.java
│   │   │   └── LocationService.java / LocationServiceImpl.java
│   │   ├── test/service/
│   │   │   ├── TelemetrySenderService.java        # RestClient utility for sending coordinates
│   │   │   └── TestRunner.java                    # Standalone CLI loop simulating coordinates
│   │   └── utils/
│   │       ├── DtoMapper.java                     # Functional DTO <-> Entity mappers
│   │       └── TelemetryFunctions.java            # Coordinate & altitude conversion functions
│   └── resources/
│       ├── application.properties                 # Active profile, H2, JPA, JSP, Actuator config
│       ├── application-dev.properties             # Dev profile (api.base.url, Jackson settings)
│       └── META-INF/resources/WEB-INF/jsp/
│           ├── coordinates.jsp                    # Real-time WebSocket + Chart.js dashboard
│           ├── common/{header,footer,navigation}.jspf
│           └── {welcome,listTodos,todo,sayHello}.jsp # Template/scaffolding JSPs
└── test/java/pt/mleiria/drone/
    ├── DroneApplicationTests.java                 # Spring context load test
    └── controller/telemetry/
        └── GlobalPositionIntControllerTest.java   # MockMvc test for global_position_int endpoint
```

---

## 3. Architecture & Data Flow

The application follows an **event-driven Spring MVC + WebSocket** architecture split into two primary flows:

### 3.1 Telemetry Ingestion & Real-Time Streaming

```text
External Drone / MAVLink Bridge
        │
        │  HTTP POST (JSON)
        ▼
Telemetry Controllers (/api/telemetry/*)
  ├── GlobalPositionIntController ──► SimpMessagingTemplate ──► /topic/location-gps (STOMP/SockJS) ──► coordinates.jsp (Chart.js)
  ├── AttitudeController
  └── CommandAckController
        │
        │  TelemetryPublisher -> RabbitMQ (drone.exchange)
        ▼
InternalLocationListener (@RabbitListener)
        │
        │  DtoMapper -> Entity
        ▼
Service Layer ──► Spring Data JPA Repositories ──► H2 Database
```

1. **Ingestion:** Telemetry REST controllers receive MAVLink-mapped JSON payloads and immediately return `204 No Content`.
2. **Message Broker:** Each controller publishes the incoming DTO to RabbitMQ (`drone.exchange`) via `TelemetryPublisher`.
3. **Persistence:** `InternalLocationListener` consumes `Attitude`, `GlobalPositionInt`, `CommandAck`, and `Location` messages from their RabbitMQ queues and persists them to H2 via their respective service and repository classes.
4. **Live Broadcast:** `GlobalPositionIntController` additionally converts the raw `GlobalPositionInt` message into a `Location` record and broadcasts it over STOMP to `/topic/location-gps`, where `coordinates.jsp` renders live-updating Chart.js graphs.

### 3.2 Drone Command Execution

```text
Client ──► POST /api/command/* ──► ArduCopterController ──► RemoteControl (Command Invoker) ──► ArduCopter ──► RestClient POST /mavlink/command_long_send
```

- `ArduCopterController` wraps `ArduCopter` actions inside `Runnable` commands passed to `RemoteControl`.
- `ArduCopter.arm()` builds an 11-element MAVLink `COMMAND_LONG` array for `MAV_CMD_COMPONENT_ARM_DISARM` (`400`) and sends it as a comma-separated payload to `${api.base.url}/mavlink/command_long_send`.

---

## 4. API Reference

### 4.1 Telemetry Endpoints (`/api/telemetry`)

| Method | Path | Request / Response | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/telemetry/attitude` | Body: `Attitude` JSON → `204 No Content` | Receives MAVLink `ATTITUDE` telemetry and persists it via event listener. |
| `GET` | `/api/telemetry/list-attitude` | Returns `List<Attitude>` | Lists all persisted attitude records. |
| `GET` | `/api/telemetry/count-attitude` | Returns `long` | Returns total number of stored attitude records. |
| `POST` | `/api/telemetry/command_ack` | Body: `CommandAck` JSON → `204 No Content` | Receives MAVLink `COMMAND_ACK` telemetry and persists it via event listener. |
| `POST` | `/api/telemetry/global_position_int` | Body: `GlobalPositionInt` JSON → `204 No Content` | Receives MAVLink `GLOBAL_POSITION_INT`, persists it, and broadcasts `Location` to `/topic/location-gps`. |

### 4.2 Drone Command Endpoints (`/api/command`)

| Method | Path | Request / Response | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/command/arm` | Content-Type: `application/json` → `204 No Content` | Sends `MAV_CMD_COMPONENT_ARM_DISARM` (`400`) with param1 = `1` to `/mavlink/command_long_send`. |
| `POST` | `/api/command/disarm` | Content-Type: `application/json` → `204 No Content` | Stubbed (see Known Gaps). |
| `POST` | `/api/command/takeoff` | Content-Type: `application/json` → `204 No Content` | Stubbed (see Known Gaps). |
| `POST` | `/api/command/land` | Content-Type: `application/json` → `204 No Content` | Stubbed (see Known Gaps). |

### 4.3 Web Views & WebSocket Endpoints

| Type | Path | Description |
| :--- | :--- | :--- |
| **HTTP GET** | `/coordinates-view` | Renders `coordinates.jsp` with live flight statistics, altitude profile, 2D flight path, speed/velocity, heading, attitude, and command ACK telemetry (rolling 500-point window). |
| **STOMP/SockJS** | `/location-gps` | WebSocket handshake endpoint. |
| **STOMP Topic** | `/topic/drone-position` | Broadcast channel emitting `GlobalPositionInt` JSON (GPS position, relative/AMSL altitude, velocity, heading). |
| **STOMP Topic** | `/topic/drone-attitude` | Broadcast channel emitting `Attitude` JSON (roll, pitch, yaw, and angular rates). |
| **STOMP Topic** | `/topic/drone-command-ack` | Broadcast channel emitting `CommandAck` JSON (command ID and MAVLink result). |
| **STOMP Topic** | `/topic/location-gps` | Broadcast channel emitting `Location` JSON (`latitude`, `longitude`, `altitude`, `timestamp`). |
| **H2 Console** | `/h2-console` | Enabled H2 web console (`jdbc:h2:mem:dronedb`, user: `sa`, password: `password`). |
| **Actuator** | `/actuator/health`, `/actuator/metrics` | Health and metrics endpoints. |

---

## 5. Configuration

Key settings in `src/main/resources/application.properties` and `application-dev.properties`:

- **Active Profile:** `spring.profiles.active=dev`
- **Database:** In-memory H2 (`jdbc:h2:mem:dronedb`) with `spring.jpa.hibernate.ddl-auto=update` (a commented file-backed H2 URL `./data/dronedb` is available in `application.properties`).
- **View Resolver:** `/WEB-INF/jsp/*.jsp`
- **Jackson (`dev`):** `spring.jackson.deserialization.fail-on-null-for-primitives=false`
- **Outbound MAVLink Bridge URL (`dev`):** `api.base.url=http://localhost:8080`

---

## 6. Running & Testing

### Run the Application
```bash
mvn spring-boot:run
```
Once running, open the real-time telemetry view at:
- `http://localhost:8080/coordinates-view`
- H2 Console: `http://localhost:8080/h2-console`

### Run Tests
```bash
mvn test
```
Existing tests:
- `DroneApplicationTests`: Verifies the Spring application context loads.
- `GlobalPositionIntControllerTest`: `@WebMvcTest` verifying `POST /api/telemetry/global_position_int` returns `204 No Content`.

---

## 7. Known Gaps & Implementation Notes

Analysis of the current codebase reveals several work-in-progress areas and inconsistencies:

1. **Incomplete Flight Commands (`ArduCopter` & `ArduCopterController`):**
   - `ArduCopter.disarm()`, `takeOff()`, and `land()` have empty method bodies.
   - `ArduCopterController.disarm()`, `takeOff()`, and `land()` call `remoteControl.setCommand(...)` without calling `remoteControl.executeCommand()`.
   - `RemoteControl` stores a single `Runnable` instance field, which is not thread-safe under concurrent HTTP requests.
2. **Altitude Scaling Issue in `GlobalPositionIntController`:**
   - `GlobalPositionInt.getRelativeAltMeters()` divides `relativeAlt` (millimeters) by `1000.0` to return meters, but `GlobalPositionIntController` then passes that value to `TelemetryFunctions.normalizeAltitude` (`h -> h * 1000.0`), scaling it back to millimeters before creating `Location`.
3. **Unused / Unwired MAVLink DTOs:**
   - `LocalPositionNed`, `NavControllerOutput`, `GpsCoords`, `DtoType`, and `MavResult` exist in `pt.mleiria.drone.mavlink.dto` but are not yet connected to any controllers, entities, or services.
4. **Mismatched Test Utility Endpoints:**
   - `TestRunner` sends `Location` payloads to `http://localhost:8080/api/telemetry/coords`, and `TelemetrySenderService` sends to `/telemetry/coords`; neither endpoint exists in the current controllers (`GlobalPositionIntController` listens at `/api/telemetry/global_position_int`).
5. **Leftover Template JSPs:**
   - `welcome.jsp`, `listTodos.jsp`, `todo.jsp`, `sayHello.jsp`, and navigation links (`/`, `/list-todos`, `/logout`) in `navigation.jspf` appear to be leftover scaffolding from a Spring Boot Todo template and have no active controller mappings.
