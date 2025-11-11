package Task7;

public class Clock {
    private double currentTime;

    private static Clock instance;

    private Clock() {
        this.currentTime = 0;
    }

    public static Clock getInstance() {
        if (instance == null) {
            instance = new Clock();
        }
        return instance;
    }

    public void setTime(double time) {
        if (time > 0) {
            this.currentTime = time;
        } else {
            System.err.println(" Error: Cannot set time to a negative value.");
        }
    }

    public void incrementTime() {
        this.currentTime += 1;
    }

    public void decrementTime() {
        this.currentTime -= 1;
    }

    public double getTime() {
        return this.currentTime;
    }

}


