public class Taxi extends Vehicle {
    private final boolean airConditioned;
    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }
    @Override
    public double calculateFare(double distanceKm) {
        double f = super.calculateFare(distanceKm);
        return airConditioned ? f * 1.20 : f;
    }
    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
