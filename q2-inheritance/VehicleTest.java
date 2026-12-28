// Name: Kyei Jonathan Kwabena
// Student ID: 22487168
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Legon"),
            new Taxi("GW-5521-24", 5.0, true),
            new IntercityBus("GT-8810-24", 45, 20.0, "STC"),
            new VipBus("VR-9001-24", 36, 30.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.printf("%s | 20km fare: GHS %.2f%n", v.getDetails(), v.calculateFare(20));
        }
    }
}