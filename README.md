# Learning Management System

A REST API built with Java, Spring Boot and MySQL.

## Features
- Manage users (admin, instructor, student)
- Manage courses and lessons
- Enroll students, with no duplicate enrollments
- Input validation

## Tech Stack
Java 25, Spring Boot, Spring Data JPA, MySQL, Maven

## How to Run
1. Install MySQL and start it.
2. Set the DB_PASSWORD environment variable.
3. Run the main application class in IntelliJ.
4. Test at http://localhost:8080

## Main Endpoints
| Method | URL | Purpose |
|---|---|---|
| POST | /api/users | Add a user |
| GET | /api/courses | List courses |
| POST | /api/courses | Add a course |
| POST | /api/lessons | Add a lesson |
| POST | /api/enrollments | Enroll a student |