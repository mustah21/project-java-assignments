package Task7;

import java.util.LinkedList;

public class ServicePoint {
    private int serviceTimePerCustomer;
    private int totalCustomersServed;
    private int totalServiceTime;
    LinkedList<Customer> queue;

    public ServicePoint(int serviceTimePerCustomer) {
        this.queue = new LinkedList<>();
        this.serviceTimePerCustomer = serviceTimePerCustomer;
        this.totalCustomersServed = 0;
        this.totalServiceTime = 0;
    }

    void addCustomer(Customer c) {
        queue.addLast(c);
    }

    Customer removeFromQueue() {
        if (!queue.isEmpty()) {
            return queue.removeFirst();
        } else {
            return null;
        }
    }

    public Customer serveCustomer() {
        if (queue.isEmpty()) {
            return null;
        }
        Customer customer = queue.poll();
        totalCustomersServed++;
        totalServiceTime += serviceTimePerCustomer;
        return customer;
    }

    public int getQueueLength() {
        return queue.size();
    }

    public int getTotalCustomersServed() {
        return totalCustomersServed;
    }

    public int getTotalServiceTime() {
        return totalServiceTime;
    }

    public boolean hasCustomers() {
        return !queue.isEmpty();
    }
}