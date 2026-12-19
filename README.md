# Chat Application (Backend)

A real-time one-to-one chat backend built with **Spring Boot**, **WebSocket (STOMP)**, **JWT authentication** and **PostgreSQL**. A static HTML page (`chat-test.html`) is included to test the whole flow in the browser. There is no separate frontend project.

> Status: **In progress**

## Features

- User registration and login with BCrypt-hashed passwords
- JWT authentication for REST APIs and the WebSocket handshake
- Real-time private messaging over WebSocket (STOMP)
- Message history saved in PostgreSQL, with an option to clear a conversation
- Typing indicator
- Online/offline presence tracking (in memory)
- File sharing in chat (png, jpg, jpeg, gif, webp, pdf; max 10 MB)
- API rate limiting: 30 requests per minute per IP (Bucket4j)
- Input validation and a global exception handler

## Tech Stack

| Area      | Technology                              |
| --------- | --------------------------------------- |
| Language  | Java 17                                 |
| Framework | Spring Boot 3.5 (Web, Data JPA, Validation) |
| Security  | Spring Security, JWT (jjwt 0.11.5)      |
| Realtime  | Spring WebSocket, STOMP                 |
| Database  | PostgreSQL                              |
| Rate limit| Bucket4j                                |
| Build     | Maven                                   |
| Test UI   | Static HTML + STOMP.js (`chat-test.html`) |

## Project Structure

```
src/main/java/com/trl_chat/
├── config/       # Security, WebSocket, web config, exception handler
├── controller/   # Auth, messages, files, profile (REST) and chat (WebSocket)
├── dto/          # Request/response objects
├── entity/       # User, ChatMessage
├── filter/       # Rate limit filter
├── repository/   # JPA repositories
├── security/     # JWT service, filters and WebSocket interceptors
└── service/      # Auth, presence, rate limit, file storage
src/main/resources/
├── application.properties
└── static/chat-test.html
```

## Prerequisites

- Java 17
- PostgreSQL (running locally)
- Maven (or use the included `mvnw` wrapper)

## Setup and Run

### 1. Clone

```bash
git clone https://github.com/trl495/chat-application.git
cd chat-application
```

### 2. Create the database

```sql
CREATE DATABASE chatdb;
```

Tables (`users`, `chat_messages`) are created automatically by Hibernate (`ddl-auto=update`).

### 3. Configure

`application.properties` has empty values for the database and JWT secret, so you must provide them. Do not commit real passwords or secrets.

Option A: set environment variables (PowerShell):

```powershell
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/chatdb"
$env:SPRING_DATASOURCE_USERNAME="postgres"
$env:SPRING_DATASOURCE_PASSWORD="your_password"
$env:SPRING_DATASOURCE_DRIVER_CLASS_NAME="org.postgresql.Driver"
$env:APP_JWT_SECRET="replace-with-a-random-string-of-at-least-32-characters"
```

Option B: create `src/main/resources/application-local.properties` (already in `.gitignore`) with the same keys, then run with the `local` profile:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/chatdb
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver
app.jwt.secret=replace-with-a-random-string-of-at-least-32-characters
```

The JWT secret must be at least 32 characters (HS256). Tokens expire after 24 hours (`app.jwt.expiration=86400000`).

### 4. Run

```bash
./mvnw spring-boot:run
# with the local profile:
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

On Windows use `mvnw.cmd`. The server starts on `http://localhost:8080`.

### 5. Try it

Open `http://localhost:8080/chat-test.html` in two browser windows, register two users, and chat between them.

## API Reference

All endpoints except `/api/auth/**`, `/files/**` and `/ws` need the header `Authorization: Bearer <token>`.

### REST

| Method | Endpoint                         | Description                          |
| ------ | -------------------------------- | ------------------------------------ |
| POST   | `/api/auth/register`             | Register (username, email, password) |
| POST   | `/api/auth/login`                | Login, returns JWT token             |
| GET    | `/api/profile`                   | Current user (protected test endpoint) |
| GET    | `/api/messages/history/{user}`   | Conversation with a user             |
| DELETE | `/api/messages/history/{user}`   | Clear conversation with a user       |
| POST   | `/api/files/upload`              | Upload a file (`file`, `recipientUsername`) |
| GET    | `/files/{name}`                  | Download an uploaded file            |

Validation rules: username 3-20 characters, valid email, password at least 6 characters.

### WebSocket (STOMP)

- Connect: `ws://localhost:8080/ws?token=<JWT>`
- Send message to `/app/chat.send` with `{ "recipientUsername": "...", "content": "..." }`
- Send typing status to `/app/chat.typing` with `{ "recipientUsername": "...", "typing": true }`
- Subscribe to `/user/queue/messages` for incoming messages
- Subscribe to `/user/queue/typing` for typing events

## Roadmap

- Group chat
- Read receipts
- Proper frontend (React)
- Docker setup

## Author

**Venkatesh**
GitHub: [trl495](https://github.com/trl495)# Chat Application (Backend)

A real-time one-to-one chat backend built with **Spring Boot**, **WebSocket (STOMP)**, **JWT authentication** and **PostgreSQL**. A static HTML page (`chat-test.html`) is included to test the whole flow in the browser. There is no separate frontend project.

> Status: **In progress**

## Features

- User registration and login with BCrypt-hashed passwords
- JWT authentication for REST APIs and the WebSocket handshake
- Real-time private messaging over WebSocket (STOMP)
- Message history saved in PostgreSQL, with an option to clear a conversation
- Typing indicator
- Online/offline presence tracking (in memory)
- File sharing in chat (png, jpg, jpeg, gif, webp, pdf; max 10 MB)
- API rate limiting: 30 requests per minute per IP (Bucket4j)
- Input validation and a global exception handler

## Tech Stack

| Area      | Technology                              |
| --------- | --------------------------------------- |
| Language  | Java 17                                 |
| Framework | Spring Boot 3.5 (Web, Data JPA, Validation) |
| Security  | Spring Security, JWT (jjwt 0.11.5)      |
| Realtime  | Spring WebSocket, STOMP                 |
| Database  | PostgreSQL                              |
| Rate limit| Bucket4j                                |
| Build     | Maven                                   |
| Test UI   | Static HTML + STOMP.js (`chat-test.html`) |

## Project Structure

```
src/main/java/com/trl_chat/
├── config/       # Security, WebSocket, web config, exception handler
├── controller/   # Auth, messages, files, profile (REST) and chat (WebSocket)
├── dto/          # Request/response objects
├── entity/       # User, ChatMessage
├── filter/       # Rate limit filter
├── repository/   # JPA repositories
├── security/     # JWT service, filters and WebSocket interceptors
└── service/      # Auth, presence, rate limit, file storage
src/main/resources/
├── application.properties
└── static/chat-test.html
```

## Prerequisites

- Java 17
- PostgreSQL (running locally)
- Maven (or use the included `mvnw` wrapper)

## Setup and Run

### 1. Clone

```bash
git clone https://github.com/trl495/chat-application.git
cd chat-application
```

### 2. Create the database

```sql
CREATE DATABASE chatdb;
```

Tables (`users`, `chat_messages`) are created automatically by Hibernate (`ddl-auto=update`).

### 3. Configure

`application.properties` has empty values for the database and JWT secret, so you must provide them. Do not commit real passwords or secrets.

Option A: set environment variables (PowerShell):

```powershell
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/chatdb"
$env:SPRING_DATASOURCE_USERNAME="postgres"
$env:SPRING_DATASOURCE_PASSWORD="your_password"
$env:SPRING_DATASOURCE_DRIVER_CLASS_NAME="org.postgresql.Driver"
$env:APP_JWT_SECRET="replace-with-a-random-string-of-at-least-32-characters"
```

Option B: create `src/main/resources/application-local.properties` (already in `.gitignore`) with the same keys, then run with the `local` profile:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/chatdb
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver
app.jwt.secret=replace-with-a-random-string-of-at-least-32-characters
```

The JWT secret must be at least 32 characters (HS256). Tokens expire after 24 hours (`app.jwt.expiration=86400000`).

### 4. Run

```bash
./mvnw spring-boot:run
# with the local profile:
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

On Windows use `mvnw.cmd`. The server starts on `http://localhost:8080`.

### 5. Try it

Open `http://localhost:8080/chat-test.html` in two browser windows, register two users, and chat between them.

## API Reference

All endpoints except `/api/auth/**`, `/files/**` and `/ws` need the header `Authorization: Bearer <token>`.

### REST

| Method | Endpoint                         | Description                          |
| ------ | -------------------------------- | ------------------------------------ |
| POST   | `/api/auth/register`             | Register (username, email, password) |
| POST   | `/api/auth/login`                | Login, returns JWT token             |
| GET    | `/api/profile`                   | Current user (protected test endpoint) |
| GET    | `/api/messages/history/{user}`   | Conversation with a user             |
| DELETE | `/api/messages/history/{user}`   | Clear conversation with a user       |
| POST   | `/api/files/upload`              | Upload a file (`file`, `recipientUsername`) |
| GET    | `/files/{name}`                  | Download an uploaded file            |

Validation rules: username 3-20 characters, valid email, password at least 6 characters.

### WebSocket (STOMP)

- Connect: `ws://localhost:8080/ws?token=<JWT>`
- Send message to `/app/chat.send` with `{ "recipientUsername": "...", "content": "..." }`
- Send typing status to `/app/chat.typing` with `{ "recipientUsername": "...", "typing": true }`
- Subscribe to `/user/queue/messages` for incoming messages
- Subscribe to `/user/queue/typing` for typing events


## Author

**Venkatesh**
GitHub: [trl495](https://github.com/trl495)
