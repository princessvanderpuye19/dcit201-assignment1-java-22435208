/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 3 (polymorphism)
 */

public class CommissionEmployee extends Employee {

    private double baseSalary;
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.baseSalary = baseSalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getsalesTotal() {
      return salesTotal;
    }
    
    @Override
    public double calculatePay() {
        return baseSalary + (salesTotal * commissionRate);
    }
     
    @Override
    public String getRole() {
        return "Commission";
    }
}


