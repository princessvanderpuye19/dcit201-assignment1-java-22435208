/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 3 (polymorphism)
 */

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0.0) {
            throw new IllegalArgumentException("Hourly rate cannot be negative");
        }
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHoursWorked(double hoursWorked) {
        if (hoursWorked < 0 || hoursWorked > 160) {
            throw new IllegalArgumentException(
                "Hours worked must be between 0 and 160");
        }
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double calculatePay() {
        if (hoursWorked <= 160.0) {
            return hourlyRate * hoursWorked;
        }
        double standardPay = hourlyRate * 160.0;
        double extraHours = hoursWorked - 160.0;
        double overtimePay = 1.5 * hourlyRate * extraHours;
        return standardPay + overtimePay;
    }

    public String getRole() {
        return "Hourly";
    }
}
