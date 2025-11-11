package Task7;

import eduni.distributions.Beta;

import java.util.ArrayList;
import java.util.List;


public class ArrivalProcess {

    private EventType eventType;
    private Beta beta;


    public ArrivalProcess(EventType eventType) {
        this.beta = new Beta(0.5, 3);
        this.eventType = eventType;
    }

    public void generateArrival(List<Event> e) {
        double interArrival = (beta.sample()) + 1;
        double newTime = (double) (Clock.getInstance().getTime() + interArrival);
        Clock.getInstance().setTime(newTime);
        Event event = new Event((long)Clock.getInstance().getTime(), this.eventType);
        e.add(event);
    }

}
