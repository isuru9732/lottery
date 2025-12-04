# Lottery Management System

A comprehensive Spring Boot Maven multi-module project implementing a public lottery draw system using layered architecture with enterprise-level design patterns. This application allows guests to select from pre-populated lottery tickets, participate in dynamic lottery draws, and calculate winnings based on predefined rules with complete audit logging.

## Table of Contents
- [Project Overview](#project-overview)
- [Project Architecture](#project-architecture)
- [Design Patterns](#design-patterns)
- [Technology Stack](#technology-stack)
- [Best Practices Implementation](#best-practices-implementation)
- [Module Structure](#module-structure)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Running with STS4 (Spring Tool Suite)](#running-with-sts4-spring-tool-suite)
  - [Running with Docker](#running-with-docker)
- [API Documentation](#api-documentation)
- [Configuration](#configuration)
- [Development Guidelines](#development-guidelines)
- [Contributing](#contributing)

## Project Overview

The Lottery Management System is an enterprise-grade Spring Boot application designed with a modular architecture following industry best practices. The system demonstrates advanced software engineering principles including layered architecture, dependency injection, aspect-oriented programming, and comprehensive audit logging.

**Key Features:**
- Multi-module Maven architecture for separation of concerns
- RESTful API design with standardized responses
- Comprehensive audit logging with AOP
- User management and authentication ready
- Lottery ticket management and random generation
- Winning calculation engine
- Cross-origin resource sharing (CORS) support
- Database integration with PostgreSQL and H2 for testing
- Dockerized deployment support

## Project Architecture

### Layered Architecture

The project implements a **3-tier layered architecture** with clear separation of concerns:

```
┌─────────────────────────────────────────┐
│           Presentation Layer            │
│            (lottery-all)                │
│    Controllers, REST APIs, Main App    │
├─────────────────────────────────────────┤
│            Business Layer               │
│          (lottery-service)              │
│   Services, AOP, Business Logic, TX    │
├─────────────────────────────────────────┤
│          Data Access Layer              │
│           (lottery-dao)                 │
│   Entities, DTOs, Repositories, JPA    │
└─────────────────────────────────────────┘
```

### Module Dependencies

```
lottery-all (WAR/JAR)
    ├── lottery-service
    │   └── lottery-dao
    │       └── Spring Boot Dependencies
    └── AspectJ (AOP Support)
```

### Package Structure

```
com.isuru.lottery/
├── lottery-all/
│   ├── controller/          # REST Controllers
│   ├── config/             # Configuration Classes
│   └── LotteryMain.java    # Main Application Class
├── lottery-service/
│   ├── service/            # Service Interfaces
│   ├── impl/               # Service Implementations
│   └── aop/                # Aspect-Oriented Programming
└── lottery-dao/
    ├── entity/             # JPA Entities
    ├── repository/         # Data Repositories
    ├── dto/                # Data Transfer Objects
    └── common/             # Shared Components
```

## Design Patterns

### 1. **Layered Pattern**
- **Implementation**: Clear separation between presentation, business, and data access layers
- **Benefits**: Maintainability, testability, modularity, and separation of concerns
- **Example**: Controllers → Services → Repositories

### 2. **Repository Pattern**
- **Implementation**: Data access abstraction through JPA repositories
- **Benefits**: Clean data access layer, easy testing with mocking
- **Technologies**: Spring Data JPA with PostgreSQL

### 3. **Service Layer Pattern**
- **Implementation**: Business logic encapsulation in service classes
- **Services**:
  - `LotteryService` - Core lottery operations
  - `UserService` - User management
  - `AuditService` - Audit logging
  - `WinningCalculatorService` - Prize calculations
  - `RandomGeneratorService` - Random number generation

### 4. **Builder Pattern**
- **Implementation**: Used extensively in DTOs with Lombok `@Builder`
- **Example**: Response objects, entity creation
- **Benefits**: Immutable object creation, fluent API

### 5. **Factory Pattern**
- **Implementation**: Static factory methods in response classes
- **Usage**: Standardized response creation (`AppResponse.ok()`, `AppResponse.error()`)

## Technology Stack

### Core Technologies
- **Java 17+**: Programming language
- **Spring Boot 3.1.5**: Application framework
- **Maven 3.6+**: Build and dependency management
- **PostgreSQL**: Production database

### Spring Framework Components
- **Spring Boot Starter Web**: REST API support
- **Spring Boot Starter Data JPA**: Database operations
- **Spring Boot Starter Validation**: Input validation

### Development Tools
- **Lombok 1.18.28**: Code generation and boilerplate reduction
- **Jackson**: JSON serialization/deserialization
- **Docker**: Containerization and deployment

### Database Support
- **PostgreSQL Driver**: Production database connectivity

## Best Practices Implementation

### 1. **Multi-Module Architecture**
- ✅ Clear module separation with defined responsibilities
- ✅ Proper dependency management between modules
- ✅ Consistent package structure across modules

### 2. **Clean Code Principles**
- ✅ Interface-based programming with service abstractions
- ✅ Single Responsibility Principle in service classes
- ✅ Dependency Inversion with Spring IoC
- ✅ Consistent naming conventions

### 3. **Enterprise Patterns**
- ✅ Repository pattern for data access
- ✅ Service layer for business logic
- ✅ DTO pattern for data transfer
- ✅ Builder pattern for object creation

### 4. **Cross-Cutting Concerns**
- ✅ Centralized exception handling
- ✅ CORS configuration for frontend integration
- ✅ Profile-based configuration management

### 5. **Data Management**
- ✅ JPA entities with proper relationships
- ✅ Database migration strategy support
- ✅ Transaction management
- ✅ Connection pooling with PostgreSQL

### 6. **Security & Validation**
- ✅ Input validation with Bean Validation
- ✅ Secure database configuration
- ✅ Environment-based configuration

## Module Structure

### 1. **lottery-all** (Presentation Layer)
**Purpose**: Main application module and REST API endpoints

**Key Components**:
- `LotteryMain.java` - Application bootstrap
- `LotteryController.java` - REST API endpoints
- Configuration classes for CORS, security, etc.

**Dependencies**: `lottery-service`

### 2. **lottery-service** (Business Layer)
**Purpose**: Business logic and service implementations

**Key Services**:
- `LotteryService` - Core lottery operations
- `UserService` - User management functionality
- `AuditService` - System audit logging
- `WinningCalculatorService` - Prize calculation logic
- `RandomGeneratorService` - Secure random number generation

**Features**:
- Transaction management
- Business validation logic

**Dependencies**: `lottery-dao`, Spring AOP, AspectJ

### 3. **lottery-dao** (Data Access Layer)
**Purpose**: Data entities, repositories, and DTOs

**Key Components**:
- JPA entities for database mapping
- Spring Data repositories
- Response DTOs (`AppResponse`, `ErrorResponseDto`, etc.)
- Database configuration and connection management

**Dependencies**: Spring Boot JPA, PostgreSQL, Validation, Lombok

## Getting Started

### Prerequisites
- **Java**: JDK 17 or higher
- **Maven**: 3.6 or higher
- **PostgreSQL**: 12+ (for production)
- **Spring Tool Suite 4**: Latest version (for STS development)
- **Docker**: Latest version (for containerized deployment)

### Running with STS4 (Spring Tool Suite)

#### Step 1: Clone and Setup
```bash
# Clone the repository
git clone <repository-url>
cd lottery
```

#### Step 2: STS4 Workspace Setup
1. **Open Spring Tool Suite 4**
2. **Create New Workspace**:
   - File → Switch Workspace → Other
   - Browse to your project directory
   - Click Launch

3. **Import Maven Project**:
   - File → Import → Existing Maven Projects
   - Browse to the cloned lottery directory
   - Select root pom.xml
   - Import all modules (lottery-all, lottery-service, lottery-dao)

#### Step 3: Database Configuration
1. **Create PostgreSQL Database**:
```sql
CREATE DATABASE lottery_db;
CREATE USER lottery_user WITH ENCRYPTED PASSWORD 'your_password';
GRANT ALL PRIVILEGES ON DATABASE lottery_db TO lottery_user;
```

2. **Configure Application Properties**:
   - Navigate to `lottery-all/src/main/resources/`
   - Copy `application.properties.example` to `application.properties`
   - Update database configuration:
```properties
server.port=8081
spring.profiles.active=dev

# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/lottery_db
spring.datasource.username=lottery_user
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

#### Step 4: Run Application in STS4
1. **Right-click on `lottery-all` module**
2. **Run As → Spring Boot App**
3. **Alternative**: Run `LotteryMain.java` as Java Application

#### Step 5: Verify Installation
- Access: `http://localhost:8081/api/v1/test`
- Expected: JSON response with success message

### Running with Docker

#### Step 1: Database Setup
**Create PostgreSQL Database**:
```bash
# Using Docker for PostgreSQL
docker run --name lottery-postgres \
  -e POSTGRES_DB=lottery_db \
  -e POSTGRES_USER=lottery_user \
  -e POSTGRES_PASSWORD=your_password \
  -p 5432:5432 \
  -d postgres:15
```

#### Step 2: Environment Configuration
```bash
# Navigate to project directory
cd lottery

# Set environment variables
export IMAGE_NAME=lottery-system
export IMAGE_TAG=latest
export DB_ENDPOINT=localhost:5432
export DB_NAME=lottery_db
export DB_USERNAME=lottery_user
export DB_PASSWORD=your_password
```

#### Step 3: Docker Build and Run
```bash
# Build the application
docker build -t ${IMAGE_NAME}:${IMAGE_TAG} .

# Run with docker-compose
docker-compose up -d
```

#### Step 4: Alternative Manual Docker Run
```bash
# Run container manually
docker run -d \
  --name lottery_system \
  -p 8081:8081 \
  -e DB_ENDPOINT=${DB_ENDPOINT} \
  -e DB_NAME=${DB_NAME} \
  -e DB_USERNAME=${DB_USERNAME} \
  -e DB_PASSWORD=${DB_PASSWORD} \
  -e PROFILE=dev \
  ${IMAGE_NAME}:${IMAGE_TAG}
```

#### Step 5: Verify Docker Deployment
```bash
# Check container status
docker ps

# View application logs
docker logs lottery_system

# Test API endpoint
curl http://localhost:8081/api/test
```

### Build Commands

#### Maven Commands
```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Package application
mvn clean package

# Install to local repository
mvn clean install

# Run specific module
cd lottery-all
mvn spring-boot:run
```

#### Docker Commands
```bash
# Build image
docker build -t lottery-system:latest .

# Run with environment variables
docker run --env-file .env lottery-system:latest

# View running containers
docker ps

# Stop container
docker stop lottery_system
```

## API Documentation

### Base Configuration
- **Base URL**: `http://localhost:8081/api/vq`
- **Content-Type**: `application/json`
- **CORS**: Enabled for all origins during development

### Response Format
All API responses follow a standardized format:

```json
{
  "data": "<response_data>",
  "meta": {
    "code": 1,
    "message": "Success"
  },
  "error": null,
  "paging": null
}
```

### Available Endpoints

#### Health Check
**GET** `/api/v1/test`
- **Description**: Verify service functionality
- **Response**: Success confirmation with service status

## Configuration

### Application Profiles
- **local**: Local development with H2 database
- **dev**: Development with PostgreSQL
- **qa**: Quality assurance environment
- **staging**: Staging environment
- **prod**: Production environment

### Environment Variables
```bash
# Database Configuration
DB_ENDPOINT=localhost:5432
DB_NAME=lottery_db
DB_USERNAME=lottery_user
DB_PASSWORD=your_password

# Application Profile
PROFILE=dev

# Docker Configuration
IMAGE_NAME=lottery-system
IMAGE_TAG=latest
```

### Database Migration
The application uses JPA with `hibernate.ddl-auto=update` for automatic schema management. For production, consider using Flyway or Liquibase for version-controlled migrations.

## Development Guidelines

### Code Standards
- Follow Spring Boot conventions and best practices
- Use Lombok annotations to reduce boilerplate code
- Implement comprehensive error handling
- Write unit tests for service layer methods
- Use dependency injection instead of static methods
- Follow RESTful API design principles
---

**Project Information**
- **Version**: 0.0.1
- **Spring Boot**: 3.1.5
- **Java**: 17+
- **Build Tool**: Maven 3.6+
- **Database**: PostgreSQL 12+
