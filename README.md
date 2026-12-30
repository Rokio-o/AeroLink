# ✈ AeroLink — Airline Reservation System

A desktop airline reservation system built with **Java Swing (MVC)** and **MySQL**. Supports two roles — Admin and Passenger — covering the full booking lifecycle from flight search to boarding pass.

---

## Screenshots

> Login → Passenger Dashboard → Flight Search → Seat Selection → Payment → Ticket

---

## Features

### Passenger
- Register and log in (by username or email)
- Search available flights by origin, destination, and date
- Visual seat map — pick an available seat
- Book a flight with automatic PNR generation
- Simulated payment (Credit Card, Debit Card, GCash, Cash)
- Boarding pass / ticket display after payment
- View all bookings with status filter (Confirmed / Pending / Cancelled)
- Cancel a booking (releases the seat)
- View and edit profile (name, email, phone, address)

### Admin
- Full flight CRUD — add, edit, delete flights with auto seat generation
- Seat management — view seat maps per flight, manually release seats
- Reports dashboard:
  - KPI cards (total bookings, revenue, today's flights, passengers)
  - Today's flights with occupancy percentages
  - Revenue by route
  - Occupancy report for all scheduled flights

---

## Tech Stack

| Layer | Technology |
|---|---|
| UI | Java Swing (null layout + GridBagLayout) |
| Architecture | MVC (Model / View / Controller) |
| Database | MySQL 8 |
| JDBC Driver | mysql-connector-java 8.0.33 |
| Build | Maven (Java 23) |
| Password Hashing | SHA-256 |

---

## Project Structure

```
AeroLink/
├── src/main/java/com/mycompany/airlinereservationsystem/
│   ├── Main.java                        # Entry point
│   ├── controller/
│   │   ├── LoginController.java
│   │   ├── RegisterController.java
│   │   ├── AdminDashboardController.java
│   │   ├── PassengerDashboardController.java
│   │   ├── FlightController.java         # Admin flight CRUD
│   │   ├── FlightSearchController.java   # Passenger search + booking
│   │   ├── SeatController.java           # Seat selection (passenger)
│   │   ├── SeatManagementController.java # Seat management (admin)
│   │   ├── PaymentController.java
│   │   ├── MyBookingsController.java
│   │   ├── PassengerProfileController.java
│   │   └── AdminReportsController.java
│   ├── model/
│   │   ├── DatabaseConnection.java       # Central JDBC factory
│   │   ├── LoginModel.java
│   │   ├── RegisterModel.java
│   │   ├── Flight.java / FlightModel.java
│   │   ├── Booking.java / BookingModel.java
│   │   ├── SeatModel.java
│   │   ├── PaymentModel.java
│   │   ├── PassengerModel.java
│   │   └── ReportsModel.java
│   └── view/
│       ├── LoginView.java
│       ├── RegisterView.java
│       ├── AdminDashboardView.java
│       ├── PassengerDashboardView.java
│       ├── FlightManagementView.java
│       ├── FlightSearchView.java
│       ├── SeatSelectionView.java
│       ├── SeatManagementView.java
│       ├── PaymentView.java
│       ├── TicketView.java
│       ├── MyBookingsView.java
│       ├── PassengerProfileView.java
│       └── AdminReportsView.java
├── images/
│   ├── aerolink-logo.png
│   ├── eye-open.png
│   └── eye-close.png
├── database_setup.sql
├── pom.xml
└── README.md
```

---

## Prerequisites

- **Java JDK 23** — [download](https://www.oracle.com/java/technologies/downloads/)
- **MySQL 8** — [download](https://dev.mysql.com/downloads/mysql/)
- **Maven** — bundled with NetBeans, or [download standalone](https://maven.apache.org/download.cgi)
- **NetBeans 22+** (optional, recommended IDE)

---

## Setup

### 1. Create the database

Open MySQL Workbench (or any MySQL client) and run:

```sql
CREATE DATABASE aerolink;
USE aerolink;
```

Then execute the full contents of `database_setup.sql`. This creates all tables and seeds:
- One admin account
- One sample passenger account
- Three aircraft
- Six sample flights
- Seats for all six flights

### 2. Configure the database connection

Open `src/main/java/.../model/DatabaseConnection.java` and update if your MySQL credentials differ:

```java
private static final String DB_URL  = "jdbc:mysql://localhost:3306/aerolink?...";
private static final String DB_USER = "root";
private static final String DB_PASS = "your_password_here";
```

### 3. Build

**Using NetBeans:**
> File → Open Project → select the `AeroLink` folder → press **F6**

**Using Maven from PowerShell:**
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-23"
& "C:\Program Files\NetBeans-24\netbeans\java\maven\bin\mvn.cmd" compile -f pom.xml
```

### 4. Run

**NetBeans:** Press the green **Run ▶** button (F6).

**PowerShell:**
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-23"
& "C:\Program Files\NetBeans-24\netbeans\java\maven\bin\mvn.cmd" exec:java -f pom.xml
```

> The first run downloads dependencies (~2 min). All subsequent runs start in seconds.

---

## Default Accounts

| Role | Username | Password |
|---|---|---|
| Admin | `admin` | `admin123` |
| Passenger | `johndoe` | `admin123` |

You can register new passenger accounts from the Login screen.

---

## Fare Calculation

| Class | Multiplier | Example (base ₱1,800) |
|---|---|---|
| Economy | 1× | ₱1,980 (+ 10% tax) |
| Business | 2× | ₱3,960 |
| First | 3× | ₱5,940 |

Fare = `base_fare × class_multiplier × 1.10` (10% tax included).

---

## Database Schema

```
admins          — admin accounts
passengers      — passenger accounts
aircraft        — aircraft models and seat counts
flights         — flight schedules with status and base fare
seats           — one row per seat per flight (tracks is_booked)
bookings        — PNR-based bookings linking passenger ↔ flight ↔ seat
payments        — payment records linked to bookings
```

All bookings and seat reservations are created in a single database transaction, preventing double-booking.

---

## Known Limitations

- Passwords are hashed with SHA-256 (no salt). Suitable for a school project; use BCrypt for production.
- No real payment gateway — payments are simulated.
- Database credentials are stored in `DatabaseConnection.java`. Move to a `.properties` file or environment variable before deploying anywhere public.

---

## Roadmap (from Agents.md)

- [ ] Cancellation refund records
- [ ] Check-in management (time-windowed)
- [ ] Notification log
- [ ] Baggage management
- [ ] Loyalty / frequent flyer points
- [ ] Multi-city / connecting flights
