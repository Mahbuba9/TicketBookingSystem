import java.util.Objects;

// Represents an event (concert, conference, etc.)
public class Event {
    private int eventId;
    private String title;
    private String date; // YYYY-MM-DD (kept simple)
    private String venue;
    private int totalSeats;
    private int availableSeats;

    // Constructor: create an event and set availableSeats == totalSeats
    public Event(int eventId, String title, String date, String venue, int totalSeats) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.venue = venue;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    // Getters
    public int getEventId() { return eventId; }
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getVenue() { return venue; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }

    // Reserve seats: reduce availableSeats if possible
    public boolean reserveSeats(int seats) {
        if (seats <= 0) return false; // invalid request
        if (seats <= availableSeats) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }

    // Cancel seats: add seats back to availableSeats (but not beyond totalSeats)
    public void cancelSeats(int seats) {
        if (seats <= 0) return;
        availableSeats += seats;
        if (availableSeats > totalSeats) availableSeats = totalSeats;
    }

    // Display concise event info (used in lists)
    public void displayInfo() {
        System.out.printf("ID: %d | %s | Date: %s | Venue: %s | Available: %d/%d%n",
            eventId, title, date, venue, availableSeats, totalSeats);
    }

    // Detailed info (used in receipts)
    public String toDetailString() {
        return String.format("%s (ID:%d) on %s at %s", title, eventId, date, venue);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Event)) return false;
        Event event = (Event) o;
        return eventId == event.eventId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(eventId);
    }
}
