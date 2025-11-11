package Task7;

public class Customer {
    private int arrivalTime;

    public Customer(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    int getArrivalTime() {
        return this.arrivalTime;
    }
    public int timeSpent(int departTime) {
        return (int) (this.arrivalTime - departTime);
    }

}
