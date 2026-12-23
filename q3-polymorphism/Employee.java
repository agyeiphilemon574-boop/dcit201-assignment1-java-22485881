public class Employee {
    private final String name;
    private final String id;
    private final double monthlySalary;
    public Employee(String name, String id, double monthlySalary) { this.name = name; this.id = id; this.monthlySalary = monthlySalary; }
    public String getName() { return name; }
    public String getId() { return id; }
    public String getRole() { return "Salaried"; }
    public double calculatePay() { return monthlySalary; }
    @Override public String toString() { return String.format("[%s] %s ^(%s^) - Pay: GHS %%.2f", id, name, getRole(), calculatePay()); }
}
