public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-1001-24", 15, 5.0),
            new Taxi("GW-2045-25", 8.0, true),
            new IntercityBus("GT-3310-24", 45, 12.0, "STC"),
            new VipBus("GN-8890-25", 30, 15.0, "VIP Jeoun", true)
        };
        for (Vehicle v : fleet) {
            System.out.printf("%s | Fare (20 km): GHS %.2f%n", v.getDetails(), v.calculateFare(20.0));
        }
    }
}
