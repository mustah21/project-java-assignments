package Task7;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Clock clock = Clock.getInstance();
        List<Event> events = new ArrayList<>();
        ArrivalProcess arrivalProcess = new ArrivalProcess(EventType.ARRIVAL);
        ServicePoint servicePoint = new ServicePoint(2);

        while (events.size() < 10) {
            arrivalProcess.generateArrival(events);
        }

        System.out.println("Last event time: " + events.get(events.size() - 1).getEventTime());

        for (Event event : events) {
            clock.setTime(event.getEventTime());
            if (event.getEventType() == EventType.ARRIVAL) {
                Customer customer = new Customer((int) clock.getTime());
                servicePoint.addCustomer(customer);
                System.out.println("Customer arrived at time: " + clock.getTime() +
                        ". Queue length: " + servicePoint.getQueueLength());
            }
        }
        clock.setTime(clock.getTime() + 5);
        int departureTime = (int) clock.getTime();

        while (servicePoint.hasCustomers()) {
            Customer servedCustomer = servicePoint.serveCustomer();
            int timeInSystem = departureTime - servedCustomer.getArrivalTime();
            System.out.println("Customer served who arrived at time: " +
                    servedCustomer.getArrivalTime() +
                    ". Time in system: " + timeInSystem +
                    ". Total customers served: " + servicePoint.getTotalCustomersServed());
            clock.setTime(clock.getTime() + 3); // Advance clock per service
        }
    }
}