# Doctor Management System (JDBC + Servlets + JSP + MySQL)

A traditional Java web application. It uses **JDBC** for database access, **Servlets** for request handling, **JSP** for pages, and **MySQL** for storage. No Spring Boot, Hibernate, React, or other frameworks are used.

## Features
- Admin login and dashboard
- Admin can add, view, and delete doctors
- Patient registration and login
- Patient can view doctors and book appointments
- Patient can view appointment status
- Admin can approve or reject appointment requests

## Requirements
- JDK 8 or later
- MySQL 8+
- Apache Tomcat 9 (important: this project uses `javax.servlet`, not `jakarta.servlet`)
- Maven
- Eclipse IDE (Dynamic Web Project / Maven project support)

## Setup
1. Open MySQL Workbench and run `database/doctor_management.sql`.
2. Open `src/main/java/com/doctorapp/util/DBConnection.java`.
3. Change `USER` and `PASSWORD` to match your MySQL account.
4. Import this folder into Eclipse as **Existing Maven Project**.
5. Right-click project > Maven > Update Project.
6. Add/configure Apache Tomcat 9 in Eclipse.
7. Run the project on Tomcat.
8. Open `http://localhost:8080/DoctorManagementSystem/`.

## Demo admin
- Username: `admin`
- Password: `admin123`

## Project structure
```
DoctorManagementSystem/
├── database/doctor_management.sql
├── src/main/java/com/doctorapp/
│   ├── dao/          (JDBC database operations)
│   ├── model/        (JavaBeans)
│   ├── servlet/      (request controllers)
│   └── util/         (DB connection)
├── src/main/webapp/  (JSP pages and CSS)
└── pom.xml
```

## Notes
- This is a learning/demo project. Passwords are stored as plain text to keep the JDBC flow easy to understand; do not use this approach in a real production system. Use password hashing, stronger validation, CSRF protection, and role-based security before deployment.
- Doctor deletion can fail if appointments already reference that doctor because of the foreign-key constraint. This prevents accidental deletion of appointment history.
- The demo admin password should be changed before any real use.
