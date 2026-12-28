/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 2 - Inheritance
 */

public class Vehicle {

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {

        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double distance) {
        return baseFare + (RATE_PER_KM * distance);
    }

    public String getDetails() {
        return "Registration: " + registrationNumber
                + ", Capacity: " + capacity;
    }
}