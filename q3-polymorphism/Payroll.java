/*
 * Name: Shuiab Jebril Ghia
 * Student ID: 22465872
 * Question: 3 - Polymorphism
 */

public class Payroll {

    public static double totalPayroll(Employee[] employees) {

        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee employee, double percentage) {
        return employee.calculatePay() * (percentage / 100);
    }

    public static void describe(Employee employee) {

        System.out.println(employee.getName() + " is a "
                + employee.getRole() + " employee.");

        if (employee instanceof HourlyEmployee hourly) {
            System.out.println("Hours worked: " + hourly.getHoursWorked());

        } else if (employee instanceof CommissionEmployee commission) {
            System.out.println("Sales total: GHS "
                    + commission.getSalesTotal());

        } else if (employee instanceof Intern) {
            System.out.println("Fixed monthly allowance: GHS 1200.00");
        }
    }
}