# Railway Reservation System

**CCA 1 — Java Programming Mini Project** (Academic Year 2026–2027)  
Department of Artificial Intelligence and Machine Learning

## Project Description
The **Railway Reservation System** is a Java-based, menu-driven console application designed to organize basic railway ticket operations. Users can view available trains and seat counts, book tickets across three categories (**General**, **Sleeper**, and **AC**), receive a unique six-digit **PNR**, view booking details by PNR, and cancel tickets to restore seat availability.

## Features
1. **View Trains**: Display train numbers, names, source/destination routes, available seats, and base fares (5 sample trains included).
2. **Book Ticket**: Accept passenger details, validate age (1–120) and category (1–3), preview category fares, generate a unique 6-digit PNR, and reserve a seat.
3. **Cancel Ticket**: Cancel an existing booking by PNR and automatically release one seat back to the train.
4. **View Booking by PNR**: Retrieve and display full ticket details using the PNR number.
5. **View All Bookings**: Display a summary table of all active bookings with PNR, passenger, train, category, and fare.
6. **Search Trains by Route**: Search trains by source and/or destination city (case-insensitive).
7. **Fare Chart Preview**: View calculated **General**, **Sleeper**, and **AC** fares for any train before booking:
   - **General**: `Base Fare`
   - **Sleeper**: `Base Fare × 1.25`
   - **AC**: `Base Fare × 1.80`

## Java OOP Concepts Used
- **Abstraction**: `Ticket` is an abstract class defining common ticket fields, `displayDetails()`, and the abstract `calculateFare()` method.
- **Inheritance**: `GeneralTicket`, `SleeperTicket`, and `ACTicket` extend `Ticket`.
- **Polymorphism**: Each ticket subclass overrides `calculateFare()` so fare calculation depends on the actual ticket object at runtime.
- **Interface**: `ReservationOperations` declares `bookTicket()`, `cancelTicket()`, and `viewBooking()`, implemented by `ReservationManager`.
- **Encapsulation**: Class fields in `Train` and `Passenger` are `private` and accessed via public getter methods.

## Project Structure
```text
Railway-Reservation-System/
├── .gitignore
├── README.md
└── src/
    ├── Main.java                   # Menu-driven entry point and sample train setup
    ├── Passenger.java              # Passenger model (name, age)
    ├── Train.java                  # Train model and seat reservation/release methods
    ├── Ticket.java                 # Abstract base ticket class
    ├── GeneralTicket.java          # General category ticket
    ├── SleeperTicket.java          # Sleeper category ticket
    ├── ACTicket.java               # AC category ticket
    ├── ReservationOperations.java  # Reservation interface
    └── ReservationManager.java     # Core booking, PNR, and cancellation logic
```

## Requirements
- **Java JDK 8 or later** (verified with JDK 17)
- Terminal / Command Prompt / PowerShell

## How to Compile and Run
Open a terminal in the project root folder, move into `src`, compile all `.java` files, and run `Main`:

```bash
cd src
javac *.java
java Main
```

## Team Members
| Name | USN |
| :--- | :--- |
| Ranjeeta | 26UG1BYAI410-T |
| Yashaswini HK | 26UG1BYAI426-T |
| Nikhil V | 26UG1BYAI416-T |
| Aravind | 26UG1BYAI435-T |

## Note
This is an educational classroom mini project. Train and booking data are stored in memory and reset when the application exits; it does not connect to a live railway reservation service.
