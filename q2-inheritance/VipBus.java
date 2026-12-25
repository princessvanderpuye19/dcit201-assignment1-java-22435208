/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 2 (Inheritance)
 */

public class VipBus extends IntercityBus {
    private final boolean hasWiFi;

    public VipBus(String registrationNumber, int capacity, double baseFare,
                  String company, boolean hasWiFi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWiFi = hasWiFi;
    }

    public boolean isHasWiFi() {
        return hasWiFi;
    }
    
    @Override
    public double calculateFare(double km) {
        double calculatedFare = super.calculateFare(km);
        if (hasWiFi) {
            calculatedFare += 1.50 * km;
        }
        return calculatedFare;
    }
    @Override
    public String getDetails() {
        String wifiStatus = hasWiFi ? "Yes" : "No";
        return super.getDetails() + ", WiFi: " + wifiStatus;
    }

}

