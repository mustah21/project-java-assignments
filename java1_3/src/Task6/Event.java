package Task6;

public class Event {
    private double eventTime;
    private String eventType;

    public Event( String eventType, double eventTime) {
        this.eventTime = eventTime;
        this.eventType = eventType;
    }

    public double getEventTime() {
        return eventTime;
    }

    public String getEventType() {
        return eventType;
    }

    @Override
    public String toString() {
        return String.format("Event(type=%s, time=%.1f)", eventType, eventTime);
    }

}
