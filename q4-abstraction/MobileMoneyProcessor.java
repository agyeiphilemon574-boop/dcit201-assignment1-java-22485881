public class MobileMoneyProcessor extends PaymentProcessor {
    private final String network;

    public MobileMoneyProcessor(String network) {
        super("MoMo");
        this.network = network;
    }

    @Override
    protected void authorize(double amount) {
        System.out.printf("Authorizing GHS %.2f on %s MoMo...%n", amount, network);
    }

    @Override
    protected void executeCharge(Payable item) {
        System.out.println("Dispatching USSD confirmation for " + item.getPaymentSummary());
    }
}