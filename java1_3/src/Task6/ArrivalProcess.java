package Task6;

import Task5.Clock;
import eduni.distributions.Bernoulli;
import eduni.distributions.Beta;
import java.util.ArrayList;
import java.util.List;
import eduni.distributions.Poisson;
import eduni.distributions.RandomGenerator;

public class ArrivalProcess {

    private String eventType;
    private Bernoulli bernoulli;
    private Beta beta;
    private Poisson poisson;
    private RandomGenerator randomGen;


    // checking different distributions
    public ArrivalProcess(String eventType, double shapeB, double shapeA) {
        this.eventType = eventType;
        this.beta = new Beta(shapeA, shapeB);
    }

    public ArrivalProcess(String eventType) {
        this.eventType = eventType;
        this.poisson = new Poisson(0.5);
        this.randomGen = new RandomGenerator();
    }

    void generateArrival(List<Event> e) {
        double interArrival = (randomGen.sample()) + 1;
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
