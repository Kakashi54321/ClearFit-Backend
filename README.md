# ClearFit Backend System

ClearFit is a demo backend system for managing fitness centers, workout slots, and user bookings.  
It showcases **Java concurrency**, **Observer pattern notifications**, and **exception handling** in a clean, extensible architecture.

---

## Features
- **Center Management**: Onboard centers, add timings, and activities.
- **Workout Slots**: Create slots with seat limits, validate timings and activities.
- **User Management**: Register users with uniqueness checks.
- **Booking System**: Thread-safe booking and cancellation using `ReentrantLock` (with optional `AtomicInteger` for seat counts).
- **Notifications**: Observer pattern to notify users when seats open up.
- **Exception Handling**: Custom exceptions for duplicate users, invalid centers, invalid workouts, and booking errors.
- **JUnit Tests**: Automated tests for functional flows and exception handling.
- **Concurrency Demo**: Multiple threads booking the same slot simultaneously.

---

## Tech Stack
- **Language**: Java 17+
- **Build Tool**: Maven
- **IDE**: IntelliJ IDEA
- **Testing**: JUnit 5

---

## Project Structure
src/ ├── main/java/com/cleartrip/clearfit/ │    ├── model/        # Core domain classes (Center, User, WorkoutSlot, SlotObserver) │    ├── service/      # Service layer (CenterService, WorkoutService, UserService) │    ├── exception/    # Custom exceptions │    └── Main.java     # Driver program └── test/java/com/cleartrip/clearfit/ └── ClearFitTest.java  # JUnit test cases


---

## ▶️ Running the Project

### 1. Clone the repository
```bash
git clone https://github.com/Kakashi54321/ClearFit-Backend.git
cd ClearFit-Backend

### 2. Build with Maven
mvn clean install

### 3. Run the demo
mvn exec:java -Dexec.mainClass="com.cleartrip.clearfit.Main"

### 4. Run tests
mvn test

Concurrency Demo
The Main.java includes a concurrency case where multiple threads attempt to book the same slot.
This demonstrates thread safety and ensures no overbooking occurs.
Example log output:
[BOOK] User 'Nilesh' booked slot at Koramangala for Weights (6-7). Seats left: 4
Thread Nilesh booking result: true
[BOOK FAILED] User 'Megha' could not book slot at Koramangala for Weights (6-7). No seats available.
Thread Megha booking result: false
Final seat availability: 0

## Testing
JUnit tests (ClearFitTest.java) cover:
- Viewing workout availability
- Booking and cancellation flows
- Observer notifications
- Exception handling (duplicate users, invalid centers, invalid workouts, non-existent slots)
### Run with:
mvn test

## License
This project is for educational/demo purposes.
Feel free to fork and extend it for your own learning.