# Finance Dashboard Backend API

## Overview

This project is a backend service developed as part of the **Zorvyn Backend Engineering Assignment**.
The application simulates a finance dashboard system where multiple users interact with financial data based on their roles and permissions.

The backend provides secure APIs for managing users, financial records, and generating analytical insights for a dashboard interface.

The system demonstrates backend architecture, data modeling, access control, and aggregation logic using modern backend development practices.

---

# Technology Stack

* Java 21
* Spring Boot
* Spring Data JPA
* Spring Security
* MySQL
* Maven
* Lombok

---

# Project Architecture

The project follows a **layered architecture** to ensure separation of concerns.

src/main/java/com.finance.finance_dashboard

* config → security configuration
* UserManagement → user and role management module
* FinancialRecord → financial transactions module
* dashboard → analytics and summary APIs
* repository → database access layer
* service → business logic layer
* controller → REST API endpoints
* dto → request and response objects

---

# Features

## 1. User and Role Management

The system supports role-based access control for managing users.

Roles supported:

* ADMIN
* ANALYST
* VIEWER

Capabilities:

* Create and manage users
* Assign roles to users
* Activate / deactivate user accounts
* Restrict actions based on roles

Access rules:

ADMIN

* Full system access
* Manage users and financial records

ANALYST

* View financial records
* Access analytical insights

VIEWER

* View dashboard summary only

---

## 2. Financial Records Management

The backend supports CRUD operations for financial transactions.

Each record contains:

* Amount
* Type (INCOME / EXPENSE)
* Category
* Date
* Notes

Supported operations:

* Create financial record
* Retrieve financial records
* Update financial record
* Delete financial record
* Filter records by category, date, or type

---

## 3. Dashboard Analytics APIs

The dashboard module provides aggregated insights for financial data.

APIs include:

* Total Income
* Total Expenses
* Net Balance
* Category-wise totals
* Recent transactions
* Monthly trends

These analytics demonstrate backend aggregation logic beyond basic CRUD operations.

---

# API Endpoints

## User Management

POST /api/users
Create new user

GET /api/users
Retrieve all users

PUT /api/users/{id}/deactivate
Deactivate user account

PUT /api/users/{id}/activate
Activate user account

---

## Financial Records

POST /api/records
Create financial record

GET /api/records
Retrieve records

PUT /api/records/{id}
Update record

DELETE /api/records/{id}
Delete record

GET /api/records/category?category=Food
Filter by category

GET /api/records/date?date=2026-04-10
Filter by date

---

## Dashboard APIs

GET /api/dashboard/summary
Returns total income, expenses, and net balance

GET /api/dashboard/category-summary
Returns category-wise financial totals

GET /api/dashboard/recent-transactions
Returns the most recent financial records

GET /api/dashboard/monthly-trends
Returns income and expense trends grouped by month

---

# Access Control

The application implements **Role-Based Access Control (RBAC)** using Spring Security.

Access Matrix

| Action            | ADMIN | ANALYST | VIEWER |
| ----------------- | ----- | ------- | ------ |
| Create Users      | Yes   | No      | No     |
| View Users        | Yes   | No      | No     |
| Create Records    | Yes   | No      | No     |
| View Records      | Yes   | Yes     | No     |
| Dashboard Summary | Yes   | Yes     | Yes    |
| Analytics         | Yes   | Yes     | No     |

---

# Database Schema

Users Table

* id
* name
* email
* password
* status
* role_id

Role Table

* id
* name

Financial Records Table

* id
* amount
* type
* category
* date
* notes

---

# Setup Instructions

1. Clone the repository

git clone <repository-url>

2. Configure database in application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=yourpassword

3. Run the application

mvn spring-boot:run

4. Test APIs using Postman or Swagger.

---

# Design Considerations

* Clear separation between controller, service, and repository layers
* DTO usage to separate internal entities from API contracts
* Role-based security implemented using Spring Security
* Aggregation logic implemented at service layer for dashboard analytics

