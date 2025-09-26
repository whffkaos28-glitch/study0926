public class DefaultMeter implements MeterInterface {
    private int meterReading;

    public DefaultMeter() {
        this.meterReading = 0;
    }

    @Override
    public double measure() {
        meterReading += 10; // 예시로 10씩 증가
        System.out.println("Current Meter Reading: " + meterReading);
        return meterReading;
    }

    @Override
    public int getMeterReading() {
        return meterReading;
    }
    
}
