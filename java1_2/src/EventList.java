import java.util.PriorityQueue;

public class EventList {
    PriorityQueue<Event> events = new PriorityQueue<>();

    void addEvent(Event e) {
        events.add(e);
    }

    Event getNextEvent() {
        return events.poll();
    }

    // Unordered List
    void printEvents() {
        int i = 1;
        for (Event e : events) {
            System.out.println(i + ": " + e);
            i++;
        }
    }

    // Ordered List
    void printAllEvents() {
        PriorityQueue<Event> duplicateEvents = new PriorityQueue<>();
        duplicateEvents.addAll(events);
        int i = 1;
        while (!duplicateEvents.isEmpty()) {
            Event tryingToPrint = duplicateEvents.poll();
            System.out.println(i + ": " + tryingToPrint);
            i++;
        }
    }
}
