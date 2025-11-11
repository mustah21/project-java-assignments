package Task5;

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

    public void changeTime(double time) {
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
    public static void main(String[] args) {
        Clock clock = Clock.getInstance();
        clock.changeTime(6);
        clock.decrementTime();
        System.out.println("Time set to: " + clock.getTime());
        clock.changeTime(3);
        clock.incrementTime();
        System.out.println("Time changed to: " + clock.getTime());

        Clock clock2 = Clock.getInstance();
        System.out.println("Time from second reference: " + clock2.getTime());

    }
}

