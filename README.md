# Data Center Management System

This project is designed to manage data centers, including data center locations, racks, units, devices, ports, and patch panels.  
It also supports user management, role-based access control, and activity logging.

---

## ✨ Features
- Define data centers with hierarchical locations (Country, Province, City, Neighborhood)
- Manage racks, units, and devices
- Attach devices to racks and manage their ports
- Connect device ports through patch panels
- User management with roles (Admin, Support, etc.)
- Activity logging for all user actions

---

## 🛠️ Technologies
- **Java 21**
- **Spring Boot**
- **Spring Data JPA**
- **PostgreSQL** (can be replaced with other databases)
- **Maven**
- **Lombok**

---

## 🚀 Getting Started
### Prerequisites
- **JDK 21**
- **Maven**
- A running **PostgreSQL** instance (or another supported database)

### Run the project
```bash
mvn spring-boot:run
