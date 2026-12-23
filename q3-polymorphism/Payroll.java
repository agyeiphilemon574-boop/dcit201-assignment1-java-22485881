public class Payroll {
    public double totalPayroll(Employee[] staff) { double t = 0; for (Employee e : staff) t += e.calculatePay(); return t; }
    public double calculateBonus(Employee e) { return e.calculatePay() * 0.10; }
    public double calculateBonus(Employee e, double percent) { return e.calculatePay() * (percent / 100.0); }
    public String describe(Employee e) {
        if (e instanceof HourlyEmployee h) return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        if (e instanceof CommissionEmployee c) return e.getName() + " made GHS " + c.getSales() + " in sales.";
        if (e instanceof Intern) return e.getName() + " is on a fixed stipend of GHS " + Intern.FIXED_STIPEND + ".";
        return e.getName() + " is on a fixed monthly salary.";
    }
}
