import java.util.LinkedList;
import java.lang.Thread;


public class ServicePoint {

    LinkedList<Customer> customers2 = new LinkedList<>();

    void addToQueue(Customer c) {
        customers2.addLast(c);
    }
    Customer removeFromQueue() {
        if (!customers2.isEmpty()) {
            return customers2.removeFirst();
        } else {
            return null;
        }
    }

    void serve() throws InterruptedException {
        int sum = 0;
        int count = 0;
        while (!customers2.isEmpty()) {
            Customer c = removeFromQueue();
            c.setStartTime();
            int sleepTime = (int) (Math.random() * 100) + 1;
            Thread.sleep(sleepTime);
            sum += sleepTime;
            count++;
            c.setEndTime();
            System.out.println("Customer id: " + c.getId() + ", waiting time in queue: "
                    + c.elapsedTime() + " Service time: " + sleepTime  + "ms");
        }
//        System.out.println("Queue is now empty");
        if  (count != 0) {
            System.out.println("Average service time: " + (sum / count) + "ms");
        } else  {
            System.out.println("Enter a valid integer in count");
        }
    }
}
