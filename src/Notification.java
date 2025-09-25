// Simple simulated notifications for booking and cancellation
public class Notification {
    public static void sendBookingNotification(User user, Booking booking) {
        System.out.printf("[Notification] Sent booking confirmation to %s (%s). Booking ID: %d%n",
            user.getName(), user.getEmail(), booking.getBookingId());
    }

    public static void sendCancellationNotification(User user, Booking booking) {
        System.out.printf("[Notification] Sent cancellation notice to %s (%s). Booking ID: %d%n",
            user.getName(), user.getEmail(), booking.getBookingId());
    }
}
