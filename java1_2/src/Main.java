public class Main {
    public static void main(String[] args) {
        Event event = new Event(14, EventType.ARRIVAL);
        Event event1 = new Event(15, EventType.EXIT);
        Event event2 = new Event(16, EventType.ARRIVAL);
        Event event3 = new Event(20, EventType.EXIT);
        Event event4 = new Event(8, EventType.ARRIVAL);
        Event event5 = new Event(3, EventType.ARRIVAL);
        Event event6 = new Event(25, EventType.EXIT);

        EventList list = new EventList();

        System.out.println("--- 1. Initial Events Added ---");
        list.addEvent(event);
        list.addEvent(event1);
        list.addEvent(event2);
        list.addEvent(event3);
        list.addEvent(event4);
        list.addEvent(event5);
        list.addEvent(event6);

        System.out.println("\n--- 2. Before removing event list printing(unordered)---");
        list.printEvents();

        Event nextEvent = list.getNextEvent();
        System.out.println("\n--- 3. Event Removed and Processed one with the shortest time---");
        System.out.println("Next Event to Process (Removed from list): " + nextEvent);


        System.out.println("\n--- 4. Remaining Events in ascending order ---");
        list.printAllEvents();
    }
}
