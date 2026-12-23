public class AbstractionTest {
    public static void main(String[] args) {
        Payable[] items = {
            new Invoice("INV-2026-01", "Lab Server Hosting", 1850.0),
            new ContractorPay("Philemon Agyei", 40.0, 55.0)
        };
        PaymentProcessor processor = new MobileMoneyProcessor("MTN");
        for (Payable item : items) {
            processor.processPayment(item);
        }
    }
}