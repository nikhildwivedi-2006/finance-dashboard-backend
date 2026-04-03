# finance-dashboard-backend

![Java](https://img.shields.io/badge/Java-21-blue)
![Spring Boot](https://img.shields.io/badge/SpringBoot-4.0.5-green)
![MySQL](https://img.shields.io/badge/Database-MySQL-orange)
![Spring Security](https://img.shields.io/badge/Security-SpringSecurity-red)

# 🏦 Finance Dashboard Backend

A production-ready backend system designed to manage financial data with role-based access control, secure authentication, and analytics support.

Built as part of the **Zorvyn FinTech Backend Developer Internship** assignment — focused on clean architecture, real-world business logic, and secure API design.

---

## 🚀 Why This Project Stands Out

- Implements **Role-Based Access Control (RBAC)** enforced at both HTTP and method level
- Uses **clean layered architecture** — Controller → Service → Repository
- Designed with **scalability and real-world financial use cases** in mind
- Follows best practices like **DTO separation, input validation, and global exception handling**
- **Soft delete** for financial records — data is never permanently lost
- **Database indexes** on frequently queried columns for performance
- **BCrypt password hashing** — passwords are never stored in plain text

---

## 🚀 Tech Stack

| Technology | Purpose |
|-----------|---------|
| Java 21 | Core Language |
| Spring Boot 4.0.5 | Backend Framework |
| Spring Security | Authentication & Authorization |
| Spring Data JPA | ORM & Database Layer |
| MySQL 8.0 | Relational Database |
| Lombok | Boilerplate Reduction |
| BCrypt | Password Hashing |

---

## 📁 Project Structure
```
io.zorvyn
├── config/
│   ├── SecurityConfig.java          → Spring Security rules & RBAC configuration
│   └── PasswordEncoderConfig.java   → BCrypt password encoder bean
│
├── controller/
│   ├── AuthController.java          → Register, login, logout, current user
│   ├── UserController.java          → User management (Admin only)
│   ├── FinancialRecordController.java → CRUD + filtering for records
│   └── DashboardController.java     → Financial summary analytics
│
├── service/
│   ├── UserService.java             → User business logic & role management
│   ├── FinancialRecordService.java  → Record CRUD, soft delete, filtering
│   └── DashboardService.java        → Analytics — income, expense, trends
│
├── repository/
│   ├── UserRepository.java          → User DB queries
│   └── FinancialRecordRepository.java → Record queries + dashboard aggregations
│
├── entity/
│   ├── User.java                    → User entity with role & active status
│   ├── FinancialRecord.java         → Financial record with soft delete & indexes
│   ├── Role.java                    → Enum: VIEWER, ANALYST, ADMIN
│   └── RecordType.java              → Enum: INCOME, EXPENSE
│
├── dto/
│   ├── request/
│   │   ├── CreateUserRequest.java         → User registration input
│   │   ├── LoginRequest.java              → Login input
│   │   ├── CreateFinancialRecordRequest.java → New record input with validation
│   │   └── UpdateFinancialRecordRequest.java → Partial update input
│   └── response/
│       ├── UserResponse.java              → Safe user output (no password)
│       ├── FinancialRecordResponse.java   → Record output with list mapping
│       └── DashboardSummaryResponse.java  → Analytics summary output
│
├── exception/
│   ├── ResourceNotFoundException.java     → 404 errors
│   ├── ResourceAlreadyExistsException.java → 409 errors
│   ├── UnauthorizedException.java         → 403 errors
│   ├── ErrorResponse.java                 → Consistent error response format
│   └── GlobalExceptionHandler.java        → Centralized exception handling
│
└── security/
├── CustomUserDetails.java             → Spring Security user wrapper
└── CustomUserDetailsService.java      → Loads user from DB for authentication
```

## 👤 Creating First Admin User

Registration API assigns `VIEWER` role by default for security reasons.
To create the first Admin, register a user via API and update role manually:
```bash
# Step 1 — Register via API
POST /api/auth/register
{
  "name": "Admin User",
  "email": "admin@example.com",
  "password": "admin123"
}

# Step 2 — Update role in MySQL
UPDATE users SET role = 'ADMIN' WHERE email = 'admin@example.com';
```

---

## 🔐 Roles & Access Control

| Role | Permissions |
|------|------------|
| **VIEWER** | View financial records and dashboard summary only |
| **ANALYST** | View records + create and update records + access dashboard |
| **ADMIN** | Full access — manage users, records, roles, and dashboard |

Access control is enforced at **two levels:**
- **HTTP level** — via `SecurityConfig` using `requestMatchers`
- **Method level** — via `@PreAuthorize` annotations on controllers

---

## 📡 API Reference

### 🔑 Auth Endpoints

| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| POST | `/api/auth/register` | Public | Register new user (default VIEWER role) |
| POST | `/api/auth/login` | Public | Login with email & password |
| POST | `/api/auth/logout` | Authenticated | Logout and invalidate session |
| GET | `/api/auth/me` | Authenticated | Get current logged in user info |

> **Login format:** `x-www-form-urlencoded` with fields `email` and `password`

---

### 👥 User Endpoints (Admin Only)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}/role?role=ANALYST` | Update user role |
| PUT | `/api/users/{id}/status?active=false` | Toggle active/inactive |
| DELETE | `/api/users/{id}` | Delete user |
| GET | `/api/users/role/{role}` | Filter users by role |

---

### 💰 Financial Record Endpoints

| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| POST | `/api/records` | Admin, Analyst | Create new record |
| GET | `/api/records` | All | Get all records |
| GET | `/api/records/{id}` | All | Get record by ID |
| PUT | `/api/records/{id}` | Admin, Analyst | Update record (partial update supported) |
| DELETE | `/api/records/{id}` | Admin | Soft delete record |
| GET | `/api/records/filter/type?type=INCOME` | All | Filter by type |
| GET | `/api/records/filter/category?category=Salary` | All | Filter by category |
| GET | `/api/records/filter/date?start=2026-01-01&end=2026-04-03` | All | Filter by date range |

**Record Request Body:**
```json
{
  "amount": 50000,
  "type": "INCOME",
  "category": "Salary",
  "date": "2026-04-03",
  "notes": "Monthly salary credit"
}
```

---

### 📊 Dashboard Endpoint

| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| GET | `/api/dashboard` | Authenticated | Get complete financial summary |

**Dashboard Response:**
```json
{
  "totalIncome": 50000.00,
  "totalExpense": 20000.00,
  "netBalance": 30000.00,
  "totalRecords": 3,
  "categoryWiseTotals": {
    "Salary": 50000.00,
    "Rent": 15000.00,
    "Food": 5000.00
  },
  "recentActivity": [...]
}
```

---

## 🛡️ Error Handling

All errors return a consistent JSON response:
```json
{
  "status": 404,
  "message": "User not found with id: 1"
}
```

Validation errors return field-level details:
```json
{
  "amount": "Amount must be greater than 0",
  "category": "Category is required",
  "date": "Date cannot be in the future"
}
```

**HTTP Status Codes used:**

| Code | Meaning |
|------|---------|
| 200 | Success |
| 201 | Created |
| 204 | No Content (delete) |
| 400 | Bad Request / Validation Error |
| 403 | Forbidden / Unauthorized Role |
| 404 | Resource Not Found |
| 409 | Conflict (email already exists) |
| 500 | Internal Server Error |

---

## 🧠 Key Design Decisions

### 1. Session Based Authentication
Spring Security's built-in session management is used instead of JWT. This keeps the implementation clean and straightforward for a dashboard system.

### 2. Soft Delete for Financial Records
Records are never permanently deleted. An `is_deleted` flag is used so data can always be recovered. This is standard practice in financial systems where audit trails matter.

### 3. Default VIEWER Role on Registration
New users receive the `VIEWER` role by default. Admin manually promotes users to higher roles. This prevents privilege escalation.

### 4. First Admin via Database
There is no public API to create an Admin directly. The first Admin is bootstrapped manually via SQL — a deliberate security decision.

### 5. Database Indexes
Indexes are added on `user_id` and `date` columns in `financial_records` table for faster filtering queries on large datasets.

### 6. Partial Update Support
The update API supports partial updates — only fields provided in the request body are updated.

### 7. Input Validation
All request DTOs use Jakarta Validation annotations. Errors are handled globally and returned as field-level messages.

---

## 📝 Assumptions

- A user can only view and manage their own financial records
- The first Admin user must be created manually via database for security
- Soft delete is used for financial records — hard delete is not supported
- Registration is open but role assignment is restricted to Admin only
- Session expires on logout or server restart
- `INCOME` and `EXPENSE` are the only supported transaction types

---

