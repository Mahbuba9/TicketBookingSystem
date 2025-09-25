# Simple Ticket Booking System (Java)

This is a beginner-friendly, humanized Java console project implementing a simple ticket booking system.
It follows the features listed in your project PDF: events, users, booking, cancellation, admin event creation,
search, payment (dummy), notifications (simulated), receipts, and booking history.

## Requirements
- Java JDK (11+ recommended)
- Any code editor (VS Code recommended)

## How to run
1. Open a terminal in the `simple-ticket-booking` folder.
2. Compile:
   ```
   javac -d out src/*.java
   ```
3. Run:
   ```
   java -cp out Main
   ```
Or use the included `run.sh` on Unix-like systems:
   ```
   chmod +x run.sh
   ./run.sh
   ```

## Notes
- This is intentionally simple and command-line based, with clear comments in code to help beginners.
- The project stores everything in-memory (ArrayLists). No database required.
- Admin password is `admin123` (hardcoded for simplicity).
