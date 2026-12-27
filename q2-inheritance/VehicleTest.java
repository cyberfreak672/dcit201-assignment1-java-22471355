// Name: Keith Annang Gogoh
// Student ID: 22471355
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Accra - Legon"),
            new Taxi("GR-2345-24", 10.0, true),
            new IntercityBus("GR-3456-24", 45, 20.0, "STC"),
            new VipBus("GR-4567-24", 40, 30.0, "VIP", true)
        };

        System.out.println("TRANSPORT FARE SYSTEM");
        System.out.println("---------------------");

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getClass().getSimpleName());
            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println();
        }

        System.out.println("ADDITIONAL TESTS");

        Taxi regularTaxi = new Taxi("GR-5678-24", 10.0, false);

        System.out.println(regularTaxi.getDetails());
        System.out.printf("Taxi without A/C fare: GHS %.2f%n",
                regularTaxi.calculateFare(20));

        VipBus bus = new VipBus(
                "GR-6789-24", 40, 30.0, "VIP", false);

        System.out.println(bus.getDetails());
        System.out.println("Company: " + bus.getCompany());
        System.out.println("Registration: " + bus.getRegistrationNumber());
        System.out.println("Capacity: " + bus.getCapacity());
    }
}