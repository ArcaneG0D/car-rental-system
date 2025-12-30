# 🚗 Car Rental System (Java + Hibernate + MySQL)

A **console-based Car Rental Management System** built using **Java**, **Hibernate ORM**, and **MySQL**.  
Designed for CRUD operations on **Car, User, Booking, and Payment** entities, with persistent storage in MySQL.  

Developed as part of a **learning / internship project**.

---

## 🚀 Features

- 🏎️ **Car Management:** Add, View, Update, Delete cars  
- 👥 **Entities Included:** User, Booking, Payment (ready for full CRUD)  
- 💾 **Persistent Storage:** All data saved in MySQL database  
- 🛠️ **Hibernate ORM:** Entity mapping and schema management  
- 🖥️ **Console Menu Driven:** Easy-to-use interactive menu for CRUD operations  
- 🔧 **Clean Project Structure:** Maven + Java + Hibernate, ready for extension  

---

## ⚙️ Tech Stack

| Category | Tools Used |
|----------|------------|
| Language | Java 23 |
| Framework / ORM | Hibernate 5.6 |
| Database | MySQL 8.x |
| Build & Dependency | Maven |
| IDE / Editor | Eclipse / VS Code |
| Version Control | Git + GitHub |

---

## 🧭 Usage Guide

### 1️⃣ Run the Project

Open `MainApp.java` in Eclipse → **Run as Java Application**  

Or from terminal (project root):

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.carrental.main.MainApp"
```

### 2️⃣ Console Menu

```
--- CAR RENTAL SYSTEM ---
1. Add Car
2. View Cars
3. Update Car
4. Delete Car
5. Exit
Choose option:
```

**Actions:**

- **Add Car:** Enter car name, type, price per day, availability status  
- **View Cars:** Displays all cars stored in DB  
- **Update Car:** Enter car ID to edit details  
- **Delete Car:** Enter car ID to remove  
- **Exit:** Close the application  

*Tip:* IDs auto-increment; deleted IDs do not fill gaps automatically (MySQL default behavior).

---

## 🌍 Database Setup

Install MySQL and create database:

```sql
CREATE DATABASE car_rental_db;
```

Open `src/main/resources/hibernate.cfg.xml` and set your credentials:

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">9833</property>
```

For first run, optionally set:

```xml
<property name="hibernate.hbm2ddl.auto">create</property>
```

Hibernate will auto-generate tables.

---

## 📝 Project Structure

```
car-rental-system
├─ pom.xml
├─ src
│  ├─ main
│  │  ├─ java
│  │  │  └─ com
│  │  │     └─ carrental
│  │  │        ├─ entity
│  │  │        │  ├─ Car.java
│  │  │        │  ├─ User.java
│  │  │        │  ├─ Booking.java
│  │  │        │  └─ Payment.java
│  │  │        ├─ util
│  │  │        │  └─ HibernateUtil.java
│  │  │        └─ main
│  │  │           └─ MainApp.java
│  │  └─ resources
│  │     └─ hibernate.cfg.xml
```

---

## ⚡ Demo Checklist

1. Run `MainApp.java`  
2. Add a few cars (e.g., Swift, Hatchback, 2000)  
3. View cars to see them listed  
4. Update/Delete cars and verify changes  
5. Optional: Open MySQL Workbench →  

```sql
SELECT * FROM cars;
```

to verify persistence  

---

## 💡 Notes / Tips

- Hibernate prints SQL by default. To hide, set:

```xml
<property name="hibernate.show_sql">false</property>
```

- For clean console experience, disable WARN/INFO logs via `log4j.properties`  
- Only Car CRUD implemented in console; User, Booking, Payment entities ready for future expansion  

---

## 🔮 Future Enhancements

- Full console CRUD for User, Booking, Payment  
- Implement booking availability check  
- Swing/JavaFX GUI or REST API with Spring Boot  
- Admin/User login and role-based features  
