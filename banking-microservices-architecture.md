# Banking Application — Spring Boot Microservices Architecture

## 1. Microservices Overview

| # | Microservice | Responsibility |
|---|---|---|
| 1 | **Eureka Server** | Service discovery/registry |
| 2 | **API Gateway** | Single entry point, routing, auth filtering, rate limiting |
| 3 | **Auth Service** | Login, JWT issuance/validation, roles, refresh tokens |
| 4 | **Customer Service** | Customer/KYC profile management |
| 5 | **Account Service** | Account creation, balance, account types |
| 6 | **Transaction Service** | Deposits, withdrawals, transfers, ledger |
| 7 | **Card Service** | Debit/credit card issuance & management |
| 8 | **Loan Service** | Loan applications, EMI schedule, approvals |
| 9 | **Notification Service** | Email/SMS/push notifications (event-driven) |
| 10 | **Audit/Logging Service** | Central audit trail of all actions |
| 11 | **Config Server** | Centralized externalized configuration |

**Supporting infra:** Kafka/RabbitMQ (async events), Redis (cache/session), Zipkin+Sleuth (tracing), Resilience4j (circuit breaker).

---

## 2. High-Level Architecture Flow

```
Client (Web/Mobile)
        │
        ▼
   API Gateway ── Eureka Server (registry)
        │              │
        ▼              ▼
  Auth Service     Config Server
        │
        ├── Customer Service ──┐
        ├── Account Service ───┤
        ├── Transaction Service┤── Kafka Bus ── Notification Service
        ├── Card Service ──────┤                 Audit Service
        └── Loan Service ──────┘
```

---

## 3. Service-by-Service Design

### 3.1 Auth Service
**Function:** Registration, login, JWT generation/validation, role-based access (CUSTOMER, ADMIN, TELLER), token refresh, password reset.

**Endpoints:**
- `POST /auth/register`
- `POST /auth/login`
- `POST /auth/refresh`
- `POST /auth/validate`

**Schema (auth_db)**
```sql
users
- id (PK, UUID)
- username (unique)
- email (unique)
- password_hash
- role (ENUM: CUSTOMER, ADMIN, TELLER)
- customer_id (FK -> Customer Service, logical ref)
- is_active
- created_at, updated_at

refresh_tokens
- id (PK)
- user_id (FK -> users.id)
- token
- expiry_date
- revoked (boolean)
```

---

### 3.2 Customer Service
**Function:** Manage customer profile, KYC documents, address, contact info.

**Endpoints:**
- `POST /customers`
- `GET /customers/{id}`
- `PUT /customers/{id}`
- `POST /customers/{id}/kyc`

**Schema (customer_db)**
```sql
customers
- id (PK, UUID)
- first_name, last_name
- dob
- email (unique)
- phone (unique)
- national_id (unique)
- address_line1, address_line2, city, state, pincode, country
- kyc_status (ENUM: PENDING, VERIFIED, REJECTED)
- created_at, updated_at

kyc_documents
- id (PK)
- customer_id (FK -> customers.id)
- doc_type (ENUM: PAN, AADHAAR, PASSPORT, etc.)
- doc_number
- doc_url
- verified (boolean)
```

---

### 3.3 Account Service
**Function:** Create/manage accounts (savings, current, fixed deposit), maintain balance (source of truth), link to customer.

**Endpoints:**
- `POST /accounts`
- `GET /accounts/{accountNumber}`
- `GET /accounts/customer/{customerId}`
- `PATCH /accounts/{id}/status`
- `PUT /accounts/{id}/balance` (internal, called by Transaction Service)

**Schema (account_db)**
```sql
accounts
- id (PK, UUID)
- account_number (unique)
- customer_id (FK -> Customer Service, logical)
- account_type (ENUM: SAVINGS, CURRENT, FD)
- balance (DECIMAL 19,4)
- currency (default INR/USD)
- status (ENUM: ACTIVE, FROZEN, CLOSED)
- branch_code
- created_at, updated_at

account_holders   -- supports joint accounts
- id (PK)
- account_id (FK -> accounts.id)
- customer_id
- relationship_type (PRIMARY, JOINT)
```

**Note:** Use **optimistic locking (@Version)** on `balance` column to prevent race conditions.

---

### 3.4 Transaction Service
**Function:** Core ledger — deposit, withdrawal, fund transfer, transaction history. Publishes events to Kafka after committing.

**Endpoints:**
- `POST /transactions/deposit`
- `POST /transactions/withdraw`
- `POST /transactions/transfer`
- `GET /transactions/account/{accountId}`

**Schema (transaction_db)**
```sql
transactions
- id (PK, UUID)
- transaction_ref (unique)
- source_account_id
- destination_account_id (nullable, for deposit/withdraw)
- amount (DECIMAL 19,4)
- transaction_type (ENUM: DEPOSIT, WITHDRAWAL, TRANSFER)
- status (ENUM: PENDING, SUCCESS, FAILED, REVERSED)
- description
- created_at

ledger_entries        -- double-entry bookkeeping
- id (PK)
- transaction_id (FK -> transactions.id)
- account_id
- entry_type (ENUM: DEBIT, CREDIT)
- amount
- balance_after
- created_at
```

**Pattern:** Use **Saga pattern** (choreography via Kafka) for cross-service consistency between Account and Transaction services — since balance update and transaction record span two services/DBs.

---

### 3.5 Card Service
**Function:** Issue/block/replace debit-credit cards, set limits, PIN management (hashed).

**Endpoints:**
- `POST /cards/issue`
- `PATCH /cards/{id}/block`
- `PUT /cards/{id}/limit`

**Schema (card_db)**
```sql
cards
- id (PK, UUID)
- card_number (encrypted/tokenized)
- account_id (FK -> Account Service, logical)
- card_type (ENUM: DEBIT, CREDIT)
- expiry_date
- cvv_hash
- pin_hash
- daily_limit
- status (ENUM: ACTIVE, BLOCKED, EXPIRED)
- created_at
```

---

### 3.6 Loan Service
**Function:** Loan application, credit evaluation, EMI schedule generation, repayment tracking.

**Endpoints:**
- `POST /loans/apply`
- `GET /loans/{id}`
- `POST /loans/{id}/approve`
- `GET /loans/{id}/emi-schedule`

**Schema (loan_db)**
```sql
loans
- id (PK, UUID)
- customer_id
- account_id (disbursement account)
- loan_type (ENUM: PERSONAL, HOME, AUTO)
- principal_amount
- interest_rate
- tenure_months
- status (ENUM: APPLIED, APPROVED, REJECTED, ACTIVE, CLOSED)
- created_at

emi_schedule
- id (PK)
- loan_id (FK -> loans.id)
- installment_no
- due_date
- emi_amount
- principal_component
- interest_component
- paid (boolean)
```

---

### 3.7 Notification Service
**Function:** Consumes Kafka events (transaction success, loan approval, card issued) → sends email/SMS/push. Stateless, mostly no DB, or a small log table.

**Schema (notification_db)**
```sql
notifications
- id (PK)
- customer_id
- channel (ENUM: EMAIL, SMS, PUSH)
- template_code
- status (ENUM: SENT, FAILED)
- sent_at
```

---

### 3.8 Audit Service
**Function:** Listens to all domain events, stores immutable audit trail for compliance.

**Schema (audit_db)**
```sql
audit_logs
- id (PK)
- service_name
- entity_type
- entity_id
- action (CREATE, UPDATE, DELETE)
- performed_by
- old_value (JSON)
- new_value (JSON)
- timestamp
```

---

## 4. Cross-Cutting Design Decisions

- **Database per service** (polyglot allowed): PostgreSQL for transactional services, MongoDB acceptable for Notification/Audit logs.
- **Communication:**
  - Sync: REST via OpenFeign for read-heavy calls (e.g., Transaction → Account balance check).
  - Async: Kafka topics — `transaction.completed`, `loan.approved`, `card.issued`, `account.created` — for eventual consistency and notification/audit fan-out.
- **Security:** API Gateway validates JWT (from Auth Service) on every request; internal service-to-service calls secured with mTLS or internal API keys.
- **Resilience:** Circuit breakers (Resilience4j) on Feign clients between Transaction ↔ Account.
- **Idempotency:** Transaction Service uses `transaction_ref` idempotency key to prevent duplicate processing on retries.
- **Consistency:** Since money movement spans Account + Transaction DBs, implement **Saga (choreography)**: Transaction Service creates a PENDING transaction → calls Account Service to debit/credit → on success publishes `transaction.completed`; on failure, compensating event reverses partial updates.

---

## 5. Suggested Tech Stack

- Spring Boot 3.x, Spring Cloud (Gateway, Eureka, Config, OpenFeign)
- Spring Security + JWT
- Spring Data JPA + PostgreSQL
- Kafka for event streaming
- Redis for caching/session
- Resilience4j for fault tolerance
- Docker + Kubernetes for deployment
- Zipkin/Sleuth or OpenTelemetry for distributed tracing
