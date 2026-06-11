# Membership Program Management System

## Overview

The Membership Program Management System is a Spring Boot application designed to manage membership subscriptions, tiers, benefits, and tier qualification rules. The system supports membership lifecycle management, configurable qualification criteria, and dynamic tier evaluation using design patterns.

## Features

* Membership Plans

  * Monthly
  * Quarterly
  * Yearly

* Membership Tiers

  * Silver
  * Gold
  * Platinum

* Subscription Management

  * Subscribe to a membership plan
  * Track active membership
  * Cancel membership
  * Upgrade membership tier
  * Downgrade membership tier

* Tier Qualification Engine

  * Order Count based qualification
  * Monthly Spend based qualification
  * Cohort based qualification
  * Rules configurable through database

* Benefits Management

  * Free Delivery
  * Priority Support
  * Membership Discounts

* API Documentation

  * Swagger OpenAPI Integration

* Concurrency Handling

  * Optimistic Locking using @Version

---

## Architecture

The application follows a layered architecture:

Controller Layer
↓
Service Layer
↓
Repository Layer
↓
Database (H2)

### Components

* Controller Layer

  * Handles REST API requests and responses

* Service Layer

  * Contains business logic

* Repository Layer

  * Handles database operations using Spring Data JPA

* Database Layer

  * H2 in-memory database

---

## Project Structure

```text
src/main/java/com/firstclub/membership

├── config
│   ├── DataInitializer
│
├── controller
│   ├── MembershipController
│   ├── SubscriptionController
│   └── TierController
│
├── dto
│   ├── SubscribeRequest
│   └── SubscriptionResponse
│
├── entity
│   ├── User
│   ├── MembershipPlan
│   ├── MembershipTier
│   ├── Benefit
│   ├── Subscription
│   └── TierRule
│
├── enums
│   ├── PlanType
│   ├── TierType
│   ├── RuleType
│   └── SubscriptionStatus
│
├── exception
│   ├── ResourceNotFoundException
│   └── GlobalExceptionHandler
│
├── factory
│   └── TierStrategyFactory
│
├── repository
│   ├── UserRepository
│   ├── MembershipPlanRepository
│   ├── MembershipTierRepository
│   ├── BenefitRepository
│   ├── SubscriptionRepository
│   └── TierRuleRepository
│
├── service
│   ├── MembershipService
│   ├── SubscriptionService
│   └── TierEvaluationService
│
└── strategy
    ├── TierEvaluationStrategy
    ├── OrderCountStrategy
    ├── MonthlySpendStrategy
    └── CohortStrategy
```
---

## Technology Stack

* Java 17
* Spring Boot 3
* Spring Data JPA
* Hibernate
* H2 Database
* Maven
* Lombok
* Swagger OpenAPI

---

## Design Patterns Used

### Strategy Pattern

Used for tier qualification evaluation.

Implemented Strategies:

* OrderCountStrategy
* MonthlySpendStrategy
* CohortStrategy

Benefits:

* Open for extension
* Easy to add new qualification rules
* Separation of business logic

### Factory Pattern

TierStrategyFactory dynamically selects the appropriate strategy implementation based on the configured rule type.

Benefits:

* Centralized strategy selection
* Improved maintainability
* Better scalability

---

## Database Entities

### User

Represents a member in the system.

### MembershipPlan

Represents available membership plans.

### MembershipTier

Represents membership levels and associated benefits.

### Benefit

Represents perks associated with membership tiers.

### Subscription

Represents user subscriptions.

### TierRule

Represents qualification criteria for membership tiers.

---

## API Endpoints

### Membership APIs

GET /api/plans

GET /api/tiers

### Subscription APIs

POST /api/subscriptions

GET /api/subscriptions/user/{userId}

PUT /api/subscriptions/{id}/cancel

PUT /api/subscriptions/{id}/upgrade

PUT /api/subscriptions/{id}/downgrade

### Tier Evaluation APIs

POST /api/tiers/evaluate/{userId}

---

## Sample Data

### Membership Plans

| Plan      | Duration | Price |
| --------- | -------- | ----- |
| Monthly   | 30 Days  | 499   |
| Quarterly | 90 Days  | 1299  |
| Yearly    | 365 Days | 3999  |

### Membership Tiers

| Tier     | Priority |
| -------- | -------- |
| Silver   | 1        |
| Gold     | 2        |
| Platinum | 3        |

### Qualification Rules

| Tier     | Rule Type     | Threshold |
| -------- | ------------- | --------- |
| Gold     | ORDER_COUNT   | 10        |
| Platinum | MONTHLY_SPEND | 20000     |
| Platinum | COHORT        | VIP       |

---

## Running the Application

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

---

## Swagger Documentation

```text
http://localhost:8080/swagger-ui/index.html
```

## H2 Database Console

```text
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:membershipdb
Username: sa
Password: (blank)
```

---

## Concurrency Handling

Optimistic locking is implemented using the @Version annotation in the Subscription entity.

This prevents lost updates when multiple requests attempt to modify the same subscription concurrently.

---
## Screenshots

### Swagger UI Overview

![Swagger UI](screenshots/swagger-home.png)

### Membership Plans API

![Plans API](screenshots/plans-api.png)

### Membership Tiers and Benefits

![Tiers API](screenshots/tiers-api.png)

### Subscription Creation

![Subscription API](screenshots/subscription-api.png)

### Tier Evaluation Engine

![Tier Evaluation](screenshots/tier-evaluation-api.png)

### Tier Rules Stored in Database

![Tier Rules](screenshots/h2-tier-rules.png)

---

## Future Enhancements

* Authentication and Authorization
* Persistent Database (MySQL/PostgreSQL)
* Real Order Service Integration
* Membership Renewal Support
* Subscription History Tracking
* Event-Driven Notifications
* Unit and Integration Test Coverage
