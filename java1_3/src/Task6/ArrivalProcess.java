package Task6;

import Task5.Clock;
import eduni.distributions.Beta;

import java.util.ArrayList;
import java.util.List;


public class ArrivalProcess {

    private String eventType;
    private Beta beta;

    // I have no idea what shapeA and shapeB inside parameters!
    public ArrivalProcess(String eventType, double shapeB, double shapeA) {
        this.eventType = eventType;
        this.beta = new Beta(shapeA, shapeB);
    }

    public ArrivalProcess(String eventType) {
        this.eventType = eventType;
        this.beta = new Beta(0.5, 3);
    }

    void generateArrival(List<Event> e) {
        double interArrival = (beta.sample()) + 1;
//        System.out.println("InterArrival: " + interArrival);
        double newTime = (double) (Clock.getInstance().getTime() + interArrival);
//        System.out.println("New Time: " + newTime);
        Clock.getInstance().changeTime(newTime);
        Event event = new Event(eventType, newTime);
        e.add(event);
    }

    public static void main(String[] args) {
        List<Event> events = new ArrayList<>();
        ArrivalProcess arrivalProcess = new ArrivalProcess("Arrival");
        while (events.size() < 10) {
            arrivalProcess.generateArrival(events);
        }
        System.out.println("Generated Events:");
        for (Event event : events) {
            System.out.println(event);
        }

    }
}
