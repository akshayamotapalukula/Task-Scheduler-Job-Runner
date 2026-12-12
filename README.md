# Task Scheduler & Job Runner Platform

## Project Overview
The Task Scheduler & Job Runner Platform is a Java Full Stack application developed using Spring Boot, Hibernate, JPA, MySQL, Thymeleaf, and Quartz Scheduler.

It allows users to create, manage, schedule, and monitor automated jobs.

## Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Thymeleaf
- Spring Security
- Quartz Scheduler
- Maven

## Main Features
- User registration and login
- Role-based access
- Job creation, editing, and deletion
- Job scheduling using cron expressions
- Job execution and status tracking
- Execution logs
- Monitoring dashboard
- Job search and filtering

## Modules
- User Management
- Job Management
- Job Scheduling
- Job Execution
- Log Management
- Dashboard Monitoring

## How to Run
1. Clone this repository.
2. Create a MySQL database named `scheduler_db`.
3. Configure your database credentials using the `DB_PASSWORD` environment variable.
4. Run the application using:

```bash
mvn spring-boot:run
```

5. Open `http://localhost:8080` in your browser.

## Project Repository
https://github.com/akshayamotapalukula/Task-Scheduler-Job-Runner

## Developer
Java Full Stack Internship Project – JV-AT-002