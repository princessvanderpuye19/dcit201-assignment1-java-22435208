/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 3 (polymorphism)
 */

public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0.0;
        for (Employee e : staff) {
            if (e != null) {
                total += e.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format("Hourly employee worked %.1f hours.", h.getHoursWorked());
        } else if (e instanceof CommissionEmployee) {
            return "Commission employee.";
        } else {
            return "Employee is on a fixed amount.";
        }
    }
}




