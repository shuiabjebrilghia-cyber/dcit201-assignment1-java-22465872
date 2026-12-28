/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 3 - Polymorphism Test
 */

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] employees = {
            new Employee("Ama Mensah", "EMP001", 5000),
            new HourlyEmployee("Kwame Asante", "EMP002", 25, 180),
            new CommissionEmployee("Akosua Owusu", "EMP003", 3000, 10000, 0.05),
            new Intern("Kofi Boateng", "EMP004")
        };

        System.out.println("EMPLOYEE PAYROLL");

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.printf(
            "%nTotal Payroll: GHS %.2f%n",
            Payroll.totalPayroll(employees)
        );

        System.out.printf(
            "Standard Bonus (10%%): GHS %.2f%n",
            Payroll.calculateBonus(employees[0])
        );

        System.out.printf(
            "Custom Bonus (15%%): GHS %.2f%n",
            Payroll.calculateBonus(employees[0], 15)
        );

        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : employees) {
            Payroll.describe(employee);
            System.out.println();
        }
    }
}