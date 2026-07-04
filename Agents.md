# AeroLink — System Modules & Roadmap

A general-purpose airline reservation system design — not tied to one airline's specific rules,
so it reads as "adaptable" to any carrier. Modeled loosely on how real airline reservation
systems (PNR-based booking, IATA-style fare classes) are structured, simplified for a school
project scope.

Current stack assumption: Java (Swing, MVC) + MySQL, matching your existing Login/Register code.

---

## Phase 1 — MVP (finish this first, this is the portfolio-worthy core)

### 1. Authentication & User Management — *done*
- Roles: Admin/Staff (manages flights, views reports) vs Passenger (books flights)
- Tables: `admins`, `passengers` (you may want to split "admins" you have from a new
  `passengers`/`customers` table so booking has someone to belong to)
- Already built: login, register

### 2. Flight & Schedule Management
- Admin CRUD for flights: flight number, origin, destination, departure/arrival time, aircraft,
  base fare, status (Scheduled / Delayed / Cancelled / Departed)
- Core tables: `aircraft` (id, model, total_seats, seat_layout), `flights` (id, flight_number,
  origin, destination, departure_time, arrival_time, aircraft_id, status, base_fare)
- Core classes: `Flight`, `FlightModel` (CRUD + search), `FlightManagementView` (admin table/grid),
  `FlightController`

### 3. Flight Search & Booking (Reservation Management)
- Passenger searches by origin/destination/date, sees available flights, picks one
- Generates a booking with a PNR (Passenger Name Record) — a 6-character alphanumeric code is
  the classic pattern, good "looks like a real airline system" detail
- Core tables: `bookings` (id, pnr, passenger_id, flight_id, seat_class, status, booking_date,
  total_fare), `booking_passengers` (for multi-passenger bookings: name, passport/ID, seat_no)
- Core classes: `Booking`, `BookingModel`, `FlightSearchView`, `BookingController`

### 4. Seat Management
- Seat map per flight/aircraft, split by class (Economy / Business / First — or simplify to
  Economy/Business for scope)
- Prevents double-booking a seat (this is the "hard part" that makes it feel like a real system —
  a transaction or unique constraint on `(flight_id, seat_no)`)
- Core tables: `seats` (flight_id, seat_no, class, is_booked)
- Core classes: `SeatMap`, `SeatModel`, `SeatSelectionView`

### 5. Fare & Payment (simulated)
- Fare calculation: base fare × class multiplier + taxes/fees
- Payment step can be simulated (no real payment gateway needed for school project) — just
  record a `payments` row and mark booking as Confirmed
- Core tables: `payments` (booking_id, amount, method, status, paid_at)
- Core classes: `PaymentModel`, `PaymentView`, `PaymentController`

### 6. Ticketing / Boarding Pass
- On confirmed payment, generate a simple ticket/boarding pass view (can be a Swing panel you
  print-to-PDF later, or just an on-screen summary + printable JOptionPane/JTextArea)
- Shows: PNR, passenger name, flight, seat, gate/boarding time (can be mocked)

### 7. Admin Dashboard / Reports
- Read-only views for admin: today's flights, occupancy % per flight, revenue by route/date range
- This is the module that makes the project "look finished" for a portfolio — it turns raw
  tables into something that reads as a decision-support tool
- Mostly SQL aggregate queries (`GROUP BY`, `COUNT`, `SUM`) — good MySQL practice too

**Phase 1 gives you a complete story: register → login → search → book → pick seat → pay →
get a ticket → admin sees it in reports. That alone is a solid, demoable portfolio project.**

---

## Phase 2 — Rounds it out (do these if time allows)

### 8. Cancellation & Refund Management
- Passenger/admin can cancel a booking; seat is released back to the seat map; refund record
  created (simulated)
- Tests your understanding of cascading state changes across tables — good for demonstrating
  transaction handling (`Connection.setAutoCommit(false)` + commit/rollback)

### 9. Check-in Management
- Simple flag/timestamp on a booking ("checked in"), maybe simulate seat reassignment or
  baggage tagging
- Can be as simple as a button that flips a status field, or as involved as time-windowed
  check-in (opens 24h before departure)

### 10. Notifications
- Simulated — no real email/SMS provider needed. A log table (`notifications`) or console
  output showing "Email sent to X: Booking confirmed" is enough to demonstrate the concept
  without adding infrastructure complexity

---

## Phase 3 — Stretch / "wow factor" (only if Phase 1 & 2 are solid and you have time left)

### 11. Baggage Management
- Baggage allowance per fare class, extra baggage fee calculation

### 12. Loyalty / Frequent Flyer Program
- Points per booking, tier status — nice touch, reuses your existing user/booking tables

### 13. Multi-city / Connecting Flights
- Search across two flight legs instead of one — meaningfully harder (graph-ish search over
  flights), good if you want to show off algorithmic thinking, but skip it if you're tight on time

---

## Suggested minimal schema (starting point — refine as you build)

```
admins(admin_id, admin_username, admin_password)
passengers(passenger_id, full_name, email, password, phone)
aircraft(aircraft_id, model, total_seats)
flights(flight_id, flight_number, origin, destination, departure_time, arrival_time,
        aircraft_id, status, base_fare)
seats(seat_id, flight_id, seat_no, class, is_booked)
bookings(booking_id, pnr, passenger_id, flight_id, status, booking_date, total_fare)
booking_passengers(id, booking_id, full_name, id_number, seat_id)
payments(payment_id, booking_id, amount, method, status, paid_at)
```

## Why this design is "general" rather than airline-specific
- No hardcoded airline name, route network, or fare rules baked into the schema — those are all
  data, not code, so the same system could plausibly run a different airline's operations by
  changing the rows, not the classes
- Fare classes, statuses, and roles are modeled as enumerable values rather than one-off
  special cases, which is the same pattern real airline reservation systems (and IATA's own
  PNR/fare-class conventions) use to stay carrier-agnostic

## Suggested build order for speed
Flight Management → Seat Management → Booking/Search → Payment → Ticket → Reports.
This order means every module you finish is immediately testable against the one before it
(you can't test booking without flights existing; you can't test payment without a booking to
pay for), so you're never blocked waiting on a later module.