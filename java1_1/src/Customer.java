import java.util.Scanner;
import java.util.LinkedList;
import java.lang.Thread;


public class Customer {
    private int id;
    private long startTime;
    private long endTime;
    private static int nextId = 1;

    public Customer() {
        id = nextId++;
    }

    void setStartTime() {
        this.startTime = System.nanoTime();
    }

    void setEndTime() {
        this.endTime = System.nanoTime();
    }

    long getEndTime() {
        return this.endTime;
    }

    long getStartTime() {
        return this.startTime;
    }

    int getId() {
        return id;
    }

    long elapsedTime() {
        return getEndTime() - getStartTime();
    }

    void printCustomer() {
        System.out.println("Customer ID: " + getId() + ",  " +
                "Start Time: " + getStartTime() +
                ", End Time: " + getEndTime() + ", Total Time: " + elapsedTime() + "\n");
    }
    String getCustomerInfo() {
        return "Customer ID: " +  getId();
    }

    public static void main(String[] args) throws InterruptedException {

        LinkedList<Customer> customers = new LinkedList<>();

        Scanner sc = new Scanner(System.in);
        boolean flag = false;

        do {
            System.out.println("Choose one from below:" + "\n" +
                    "1: Adding to queue\n" +
                    "2: Removing from queue\n" +
                    "3: Print Linked List\n" +
                    "4: Exit");

            switch (sc.nextLine()) {
                case "1":
                    Customer c = new Customer();
                    c.setStartTime();
                    customers.addFirst(c);
                    System.out.println("Customer ID: " + c.getId() + " has joined the queue. Start time: " + c.getStartTime());
                    Thread.sleep(100);
                    break;
                case "2":

                    Customer removed = customers.removeLast();
                    removed.setEndTime();
                    System.out.println(removed.getCustomerInfo() +
                            " has been removed from the list. Time spent in queue " + (removed.getStartTime() - removed.getEndTime()) );

                    break;
                case "3":
                    for (Customer cust : customers) {
                        cust.printCustomer();
                    }
                    break;
                case "4":
                    flag = true;

            }
        } while (!flag);

    }
}

