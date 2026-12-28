/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 2 - Inheritance
 */

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity,
                  double baseFare, String company, boolean hasWifi) {

        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double distance) {
        return super.calculateFare(distance) * 1.50;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", WiFi: " + hasWifi;
    }
}