public class Vehicle {
    public static final double RATE_PER_KM = 1.50;
    private final String registrationNumber;
    private final int capacity;
    private final double baseFare;
    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }
    public final String getRegistrationNumber() { return registrationNumber; }
    public int getCapacity() { return capacity; }
    public double calculateFare(double distanceKm) { return baseFare + (distanceKm * RATE_PER_KM); }
    public String getDetails() { return "Reg: " + registrationNumber + " | Capacity: " + capacity; }
}
