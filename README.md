# Employee Management System

A simple **Employee Management System** where HR can manage employees, and Project Managers can manage projects and assignments. Permissions are role-based, supporting three roles: **HR**, **PROJECT_MANAGER**, and **DEVELOPER**.

---

## Features

- **Employee APIs**: Create, update, and manage employee details, including scores and salary (HR role).
- **Project APIs**: Create and manage projects (Project Manager role).
- **Assignment APIs**: Assign or un-assign employees to projects (Project Manager role).

---

## Roles & Permissions

| Role              | Permissions                                                  |
|------------------|--------------------------------------------------------------|
| HR               | View employees, Create employees, Update scores and salaries |
| PROJECT_MANAGER  | View employees, Create projects, assign/un-assign employees  |
| DEVELOPER        | View profile with assigned projects                          |

---

## Technologies

- **Java**: 21
- **Spring Boot**: 3.5.12
- **Database**: MySQL
- **Containerization**: Docker

---

## Build the project

```bash
mvn clean package
```

This command will:
- Build the JAR file
- Run test cases
- Generate REST documentation

## Build & Run with Docker
```bash
docker compose up -d --build
```