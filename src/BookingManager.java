import java.util.ArrayList;

// Manages bookings: create, cancel, list. Keeps booking history.
public class BookingManager {
    private ArrayList<Booking> bookings;

    public BookingManager() {
        bookings = new ArrayList<>();
    }

    // Try to book seats: reserve on event, create booking record, print receipt
    public void bookTicket(int bookingId, User user, Event event, int seats) {
        if (seats <= 0) {
            System.out.println("You must book at least 1 seat.");
            return;
        }
        if (event.reserveSeats(seats)) {
            Booking b = new Booking(bookingId, user, event, seats);
            bookings.add(b);
            System.out.println("Booking successful!");
            b.printReceipt();
            // Simulate notification
            Notification.sendBookingNotification(user, b);
        } else {
            System.out.println("Booking failed: Not enough available seats.");
        }
    }

    // Cancel booking by ID: restore seats and remove record
    public void cancelBooking(int bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            if (b.getBookingId() == bookingId) {
                b.getEvent().cancelSeats(b.getSeatsBooked());
                bookings.remove(i);
                System.out.println("Booking canceled successfully. Seats were released.");
                // Simulate notification
                Notification.sendCancellationNotification(b.getUser(), b);
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }

    // Show all bookings (history)
    public void showAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            System.out.println("\nAll Bookings:");
            for (Booking b : bookings) {
                b.displayBookingInfo();
            }
        }
    }
}
