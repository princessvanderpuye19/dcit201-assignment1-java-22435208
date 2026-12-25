/*
 * Name:VANDERPUYE PRINCESS
 * Student ID:22435208
 * Question: 3 (polymorphism)
 */

public class Intern extends Employee {

public Intern(String name, String staffId) {
        super(name, staffId,1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
