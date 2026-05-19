# Bill Generate Notification System

A Spring Boot based Billing & Stock Management System with Email, SMS, and WhatsApp Notification integration.

---

## 🚀 Features

- Customer Management
- Product & Stock Management
- Bill Generation System
- Low Stock Alert
- Email Notifications
- SMS Notifications using Twilio
- WhatsApp Notifications
- REST API Architecture
- Global Exception Handling
- MySQL Database Integration

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Twilio API
- SendGrid
- Maven

---

## 📂 Project Structure

```bash
src/main/java/com/Harsh/Bill/Generate
│
├── Config
├── Controller
├── DTO
├── Model
├── Repository
├── Service
└── Exception Handler
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```bash
git clone https://github.com/saho03/Bill-Generate-Notification.git
```

---

### 2️⃣ Configure Database

Create MySQL Database:

```sql
CREATE DATABASE e_commerce_db;
```

---

### 3️⃣ Update application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/e_commerce_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

twilio.account.sid=YOUR_TWILIO_SID
twilio.auth.token=YOUR_TWILIO_TOKEN
twilio.phone.number=YOUR_TWILIO_NUMBER
```

---

### 4️⃣ Run Project

```bash
mvn spring-boot:run
```

---

## 📬 API Modules

### Customer APIs
- Add Customer
- Get Customer
- Update Customer
- Delete Customer

### Product APIs
- Add Product
- Update Stock
- Low Stock Alert

### Billing APIs
- Generate Bill
- Send Notification

---

## 🔔 Notification Services

- Email Notification
- SMS Notification
- WhatsApp Notification

---

## 📌 Future Improvements

- JWT Authentication
- Admin Dashboard
- PDF Bill Download
- Docker Deployment
- Cloud Hosting

---

## 👨‍💻 Author

**Shubham Saho**

GitHub: https://github.com/saho03

---

## ⭐ Support

If you like this project, give it a ⭐ on GitHub.
