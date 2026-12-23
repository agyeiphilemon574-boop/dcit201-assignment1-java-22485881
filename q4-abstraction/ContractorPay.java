public class ContractorPay implements Payable {
    private final String contractorName;
    private final double hours;
    private final double rate;

    public ContractorPay(String contractorName, double hours, double rate) {
        this.contractorName = contractorName;
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    public double getPaymentAmount() {
        return hours * rate;
    }

    @Override
    public String getPaymentSummary() {
        return "Contractor " + contractorName + " (" + hours + " hrs)";
    }
}