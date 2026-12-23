public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = { new Employee("Kojo Mensah", "EMP001", 4500.0), new HourlyEmployee("Akua Boateng", "EMP002", 35.0, 175.0), new CommissionEmployee("Kwame Owusu", "EMP003", 2000.0, 15000.0, 0.08), new Intern("Philemon Agyei", "22485881") };
        Payroll p = new Payroll();
        for (Employee e : staff) { System.out.println(e); System.out.println("  " + p.describe(e)); }
        System.out.printf("Total Payroll: GHS %%.2f%%n", p.totalPayroll(staff));
        System.out.printf("Bonus 10%%%%: GHS %%.2f | 15%%%%: GHS %%.2f%%n", p.calculateBonus(staff[2]), p.calculateBonus(staff[2], 15.0));
    }
}
