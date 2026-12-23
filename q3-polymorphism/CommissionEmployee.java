public class CommissionEmployee extends Employee {
    private final double sales;
    private final double commissionRate;
    public CommissionEmployee(String name, String id, double baseSalary, double sales, double commissionRate) { super(name, id, baseSalary); this.sales = sales; this.commissionRate = commissionRate; }
    public double getSales() { return sales; }
    @Override public String getRole() { return "Commission"; }
    @Override public double calculatePay() { return super.calculatePay() + (sales * commissionRate); }
}
