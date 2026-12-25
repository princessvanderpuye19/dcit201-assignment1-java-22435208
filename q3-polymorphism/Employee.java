/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 3 (polymorphism)
 */

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getnmae() {
        return name;
    }

    public String getstaffId() {
        return staffId;
  }
  public double calculatePay() {
    return monthlySalary;
  }
  public String getRole() {
    return "salaried";
}

@Override
 public String toString() {
     return String.format("%s (%s): GHS %.2f",name, staffId, calculatePay());
 }
    
 }

