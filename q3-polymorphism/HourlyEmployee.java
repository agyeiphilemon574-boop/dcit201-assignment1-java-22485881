public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;
    public HourlyEmployee(String name, String id, double hourlyRate, double hoursWorked) { super(name, id, 0.0); this.hourlyRate = hourlyRate; this.hoursWorked = hoursWorked; }
    public double getHoursWorked() { return hoursWorked; }
    @Override public String getRole() { return "Hourly"; }
    @Override public double calculatePay() { return hoursWorked <= 160 ? hoursWorked * hourlyRate : (160 * hourlyRate) + ((hoursWorked - 160) * hourlyRate * 1.5); }
}
