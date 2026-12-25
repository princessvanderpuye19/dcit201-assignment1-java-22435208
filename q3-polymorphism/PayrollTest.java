/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 3 (polymorphism)
 */

public class PayrollTest {
    public static void main(String[] args) {
        Employee salaried = new Employee("Ama Mensah", "STF-001", 4500.0);
        Employee hourly = new HourlyEmployee("Kwame Boateng", "STF-002", 25.0, 170.0);
        Employee commission = new CommissionEmployee("Efua Owusu", "STF-003", 2000.0, 15000.0, 0.05);
        Employee intern = new Intern("Kojo Ansah", "STF-004");

        Employee[] staff = { salaried, hourly, commission, intern };

        System.out.println("=== Staff Details ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\n=== Total Payroll ===");
        System.out.printf("Total: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonus Check (for Efua Owusu) ===");
        System.out.printf("Default (10%%): GHS %.2f%n", Payroll.calculateBonus(commission));
        System.out.printf("Custom (15%%): GHS %.2f%n", Payroll.calculateBonus(commission, 15.0));

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
    
}


