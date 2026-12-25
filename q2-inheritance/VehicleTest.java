/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 2 (Inheritance)
 */

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-25", 20, 10.0, "Accra - Adenta"),
            new Taxi("GR-3456-13", 15, true),
            new IntercityBus("GR-3443-17", 10, 20.0, "MetroTransport"),
            new VipBus("GE-8876-22", 30, 30.0, "VIP", true)
        };

        double tripDistance = 20;
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("%.0f km tripFare: GHS %.2f%n%n", tripDistance, vehicle.calculateFare(tripDistance));

        }
    }

    }
