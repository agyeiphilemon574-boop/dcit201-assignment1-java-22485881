public class VipBus extends IntercityBus {
    private final boolean hasWifi;
    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }
    @Override
    public double calculateFare(double distanceKm) {
        return super.calculateFare(distanceKm) * 1.5;
    }
    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
