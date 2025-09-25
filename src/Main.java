import java.util.Scanner;

// Main entry point: friendly console menu implementing all required features
public class Main {
    public static void main(String[] args) {
        EventManager eventManager = new EventManager();
        UserManager userManager = new UserManager();
        BookingManager bookingManager = new BookingManager();

        Scanner scanner = new Scanner(System.in);

        // Seed with a couple of sample events
        eventManager.addEvent(new Event(1, "Rock Concert", "2025-06-10", "City Arena", 100));
        eventManager.addEvent(new Event(2, "Tech Conference", "2025-07-05", "Convention Center", 200));

        int userIdCounter = 1;
        int bookingIdCounter = 1;
        int eventIdCounter = 3; // already used 1 and 2 above

        while (true) {
            System.out.println("\n=== Simple Ticket Booking System ===");
            System.out.println("1. View Events");
            System.out.println("2. Register User");
            System.out.println("3. View Users");
            System.out.println("4. Book Ticket");
            System.out.println("5. View Bookings");
            System.out.println("6. Cancel Booking");
            System.out.println("7. Add New Event (Admin)");
            System.out.println("8. Search Events");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int option;
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception ex) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (option == 1) {
                eventManager.listEvents();

            } else if (option == 2) {
                System.out.print("Enter your name: ");
                String name = scanner.nextLine().trim();
                System.out.print("Enter your email: ");
                String email = scanner.nextLine().trim();
                User u = new User(userIdCounter, name, email);
                userManager.registerUser(u);
                userIdCounter++;

            } else if (option == 3) {
                userManager.listUsers();

            } else if (option == 4) {
                userManager.listUsers();
                System.out.print("Enter your User ID: ");
                int uid = Integer.parseInt(scanner.nextLine().trim());
                User user = userManager.findUserById(uid);
                if (user == null) {
                    System.out.println("User not found. Please register first.");
                    continue;
                }
                eventManager.listEvents();
                System.out.print("Enter Event ID to book: ");
                int eid = Integer.parseInt(scanner.nextLine().trim());
                Event event = eventManager.findEventById(eid);
                if (event == null) {
                    System.out.println("Event not found.");
                    continue;
                }
                System.out.print("Enter number of seats: ");
                int seats = Integer.parseInt(scanner.nextLine().trim());

                // Simple price calculation for demo (e.g., 50 per seat)
                double amount = seats * 50.0;
                System.out.printf("Total amount: %.2f%n", amount);
                System.out.print("Proceed to payment? (yes/no): ");
                String yn = scanner.nextLine().trim().toLowerCase();
                if (yn.equals("yes") || yn.equals("y")) {
                    boolean paid = Payment.processPayment(amount);
                    if (paid) {
                        // book only after payment success
                        bookingManager.bookTicket(bookingIdCounter, user, event, seats);
                        bookingIdCounter++;
                    } else {
                        System.out.println("Payment failed. Booking cancelled.");
                    }
                } else {
                    System.out.println("Booking aborted by user.");
                }

            } else if (option == 5) {
                bookingManager.showAllBookings();

            } else if (option == 6) {
                bookingManager.showAllBookings();
                System.out.print("Enter Booking ID to cancel: ");
                int bid = Integer.parseInt(scanner.nextLine().trim());
                bookingManager.cancelBooking(bid);

            } else if (option == 7) {
                System.out.print("Enter admin password: ");
                String pwd = scanner.nextLine().trim();
                if (!pwd.equals("admin123")) {
                    System.out.println("Incorrect password.");
                    continue;
                }
                System.out.print("Enter event title: ");
                String title = scanner.nextLine().trim();
                System.out.print("Enter event date (YYYY-MM-DD): ");
                String date = scanner.nextLine().trim();
                System.out.print("Enter event venue: ");
                String venue = scanner.nextLine().trim();
                System.out.print("Enter total seats: ");
                int seats = Integer.parseInt(scanner.nextLine().trim());
                Event ev = new Event(eventIdCounter, title, date, venue, seats);
                eventManager.addEvent(ev);
                eventIdCounter++;

            } else if (option == 8) {
                System.out.println("Search by: 1) Title  2) Date");
                System.out.print("Choose: ");
                int s = Integer.parseInt(scanner.nextLine().trim());
                if (s == 1) {
                    System.out.print("Enter title keyword: ");
                    String kw = scanner.nextLine().trim().toLowerCase();
                    boolean found = false;
                    for (Event e : eventManager.getAllEvents()) {
                        if (e.getTitle().toLowerCase().contains(kw)) {
                            e.displayInfo();
                            found = true;
                        }
                    }
                    if (!found) System.out.println("No events found with that title.");
                } else if (s == 2) {
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String d = scanner.nextLine().trim();
                    boolean found = false;
                    for (Event e : eventManager.getAllEvents()) {
                        if (e.getDate().equals(d)) {
                            e.displayInfo();
                            found = true;
                        }
                    }
                    if (!found) System.out.println("No events found on that date.");
                } else {
                    System.out.println("Invalid search option.");
                }

            } else if (option == 9) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}
