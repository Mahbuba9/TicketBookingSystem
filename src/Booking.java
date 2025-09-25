// Represents a booking made by a user for an event
public class Booking {
    private int bookingId;
    private User user;
    private Event event;
    private int seatsBooked;

    public Booking(int bookingId, User user, Event event, int seatsBooked) {
        this.bookingId = bookingId;
        this.user = user;
        this.event = event;
        this.seatsBooked = seatsBooked;
    }

    public int getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public Event getEvent() { return event; }
    public int getSeatsBooked() { return seatsBooked; }

    // Display booking list
    public void displayBookingInfo() {
        System.out.println("------------------------------");
        System.out.printf("Booking ID: %d\nUser: %s (%s)\nEvent: %s\nSeats: %d%n",
            bookingId, user.getName(), user.getEmail(), event.getTitle(), seatsBooked);
        System.out.println("------------------------------");
    }

    // Print ticket/receipt
    public void printReceipt() {
        System.out.println("\n================ TICKET RECEIPT ================");
        System.out.printf("Booking ID   : %d%n", bookingId);
        System.out.printf("Customer     : %s%n", user.getName());
        System.out.printf("Email        : %s%n", user.getEmail());
        System.out.println("-----------------------------------------------");
        System.out.printf("Event        : %s%n", event.getTitle());
        System.out.printf("Date         : %s%n", event.getDate());
        System.out.printf("Venue        : %s%n", event.getVenue());
        System.out.printf("Seats Booked : %d%n", seatsBooked);
        System.out.println("===============================================\n");
    }
}
