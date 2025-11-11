package Task7;

import java.util.PriorityQueue;

public class EventList {
    PriorityQueue<Event> events = new PriorityQueue<>();

    void addEvent(Event e) {
        events.add(e);
    }

    Event getNextEvent() {
        return events.poll();
    }

}