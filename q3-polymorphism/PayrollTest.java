// Name: <Kyei Jonathan Kwabena>
// Student ID: 22487168
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Dr. Mensah", "STF-001", 6500.0);
        staff[1] = new HourlyEmployee("Kojo Owusu", "STF-002", 40.0, 175.0);
        staff[2] = new CommissionEmployee("Efia Darko", "STF-003", 2500.0, 15000.0, 0.08);
        staff[3] = new Intern("Yaw Appiah", "STF-004");

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  " + Payroll.describe(e));
        }

        System.out.println();
        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));
    }
}