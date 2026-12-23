public class Invoice implements Payable {
    private final String invoiceId;
    private final String description;
    private final double amount;

    public Invoice(String invoiceId, String description, double amount) {
        this.invoiceId = invoiceId;
        this.description = description;
        this.amount = amount;
    }

    @Override
    public double getPaymentAmount() {
        return amount;
    }

    @Override
    public String getPaymentSummary() {
        return "Invoice " + invoiceId + " (" + description + ")";
    }
}