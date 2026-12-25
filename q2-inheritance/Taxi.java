/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 2 (Inheritance)
 */

public class Taxi extends Vehicle {
    private final boolean airConditioned;
    
    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }
    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double calculatedFare = super.calculateFare(km);
        if (airConditioned) {
            calculatedFare += 1.20 * km;
        }
        return calculatedFare;
    }
    @Override
    public String getDetails() {
        String airConditionedStatus = airConditioned ? "Yes" : "No";
        return super.getDetails() + ", Air Conditioned: " + airConditionedStatus;
    }

    }

