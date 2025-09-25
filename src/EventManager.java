import java.util.ArrayList;

// Manages a list of events and basic operations like add/list/search/find
public class EventManager {
    private ArrayList<Event> events;

    public EventManager() {
        events = new ArrayList<>();
    }

    // Add a new event to the list
    public void addEvent(Event event) {
        events.add(event);
        System.out.println("Event added: " + event.getTitle());
    }

    // List all events or a message if none exist
    public void listEvents() {
        if (events.isEmpty()) {
            System.out.println("No events available.");
        } else {
            System.out.println("\nAvailable Events:");
            for (Event e : events) {
                e.displayInfo();
            }
        }
    }

    // Return the underlying list (used by search and other parts)
    public ArrayList<Event> getAllEvents() {
        return events;
    }

    // Find event by ID, or null if not found
    public Event findEventById(int id) {
        for (Event e : events) {
            if (e.getEventId() == id) return e;
        }
        return null;
    }
}
