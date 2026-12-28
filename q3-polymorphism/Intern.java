/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 3 - Polymorphism
 */

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}