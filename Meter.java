public class Meter {
    private int meterReading;

    public Meter() {
        this.meterReading = 0;
    }

    public void addReading(int amount) {
        if (amount > 0) {
            meterReading += amount;
        } else {
            System.out.println("Amount must be positive.");
        }
    }

    public int getMeterReading() {
        return meterReading;
    }

    public void resetMeter() {
        meterReading = 0;
        System.out.println("Meter reset to zero.");
    }

    public static void displayInfo() {
        System.out.println("This is a Meter class.");
    }
}
