/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 2 - Inheritance Test
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 18, 10.00, "Madina to Legon"),
            new Taxi("GR-5678-24", 20.00, true),
            new IntercityBus("GR-9012-24", 45, 50.00, "STC"),
            new VipBus("GR-3456-24", 30, 80.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                "Fare for 20 km: GHS %.2f%n%n",
                vehicle.calculateFare(20)
            );
        }
    }
}