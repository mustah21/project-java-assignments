package Task7;


public class Event implements Comparable<Event> {
    private long eventTime;
    private EventType eventType;

    public Event(long eventTime, EventType eventType) {
        this.eventTime = eventTime;
        this.eventType = eventType;
    }

    public long getEventTime() {
        return eventTime;
    }
    public EventType getEventType() {
        return eventType;
    }

    @Override
    public int compareTo(Event otherEvent) {
        return Long.compare(eventTime, otherEvent.eventTime);
    }
    @Override
    public String toString() {
        return "Event: " + " eventTime = " + eventTime + ", eventType = " + eventType;
    }

}
