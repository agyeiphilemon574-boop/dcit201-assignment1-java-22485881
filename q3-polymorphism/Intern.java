public class Intern extends Employee {
    public static final double FIXED_STIPEND = 1200.0;
    public Intern(String name, String id) { super(name, id, FIXED_STIPEND); }
    @Override public String getRole() { return "Intern"; }
    @Override public double calculatePay() { return super.calculatePay(); }
}
