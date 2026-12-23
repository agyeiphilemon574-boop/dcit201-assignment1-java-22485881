public abstract class PaymentProcessor {
    private final String providerName;

    protected PaymentProcessor(String providerName) {
        this.providerName = providerName;
    }

    public String getProviderName() {
        return providerName;
    }

    public final void processPayment(Payable item) {
        double amount = item.getPaymentAmount();
        if (amount <= 0) {
            System.out.println("[" + providerName + "] Skipped invalid amount for: " + item.getPaymentSummary());
            return;
        }
        authorize(amount);
        executeCharge(item);
        System.out.printf("[%s] Paid GHS %.2f -> %s%n", providerName, amount, item.getPaymentSummary());
    }

    protected abstract void authorize(double amount);
    protected abstract void executeCharge(Payable item);
}