// Name: Philemon Agyei | ID: 22485881 | Question 1
public class MobileWallet {
    public static final double DAILY_LIMIT = 5000.0;
    private final String ownerName;
    private final String phoneNumber;
    private double balance;
    private String pin;
    private double withdrawnToday;
    public MobileWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}$")) throw new IllegalArgumentException("Invalid phone");
        if (pin == null || !pin.matches("\\d{4}$")) throw new IllegalArgumentException("Invalid PIN");
        this.ownerName = ownerName; this.phoneNumber = phoneNumber; this.pin = pin;
    }
    public boolean deposit(double amount) { if (amount <= 0) return false; balance += amount; return true; }
    public boolean withdraw(double amount, String pin) {
        if (pin == null || !pin.equals(this.pin) || amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) return false;
        balance -= amount; withdrawnToday += amount; return true;
    }
    public boolean transfer(MobileWallet receiver, double amount, String pin) {
        if (receiver == null || receiver == this || !withdraw(amount, pin)) return false;
        if (!receiver.deposit(amount)) { balance += amount; withdrawnToday -= amount; return false; }
        return true;
    }
    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !oldPin.equals(this.pin) || newPin == null || !newPin.matches("\\d{4}$")) return false;
        this.pin = newPin; return true;
    }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public String getMaskedPhoneNumber() { return phoneNumber.substring(0,3) + "****" + phoneNumber.substring(phoneNumber.length()-3); }
    @Override public String toString() { return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhoneNumber(), balance); }
}
