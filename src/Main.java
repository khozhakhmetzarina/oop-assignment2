public class Main {
    public static void main(String[] args) {
        Agent sharedAgent = new Agent("Aigerim Nurlan", "Astana Realty", 3.5);

        Apartment apt = new Apartment(
                75.0, 1200.0, "Mangilik El 24", "Astana", "010000",
                sharedAgent, 8, 45.0
        );
        House house = new House(
                180.0, 1100.0, "Kabanbay Batyr 102", "Astana", "010000",
                sharedAgent, 450.0
        );
        Penthouse penthouse = new Penthouse(
                160.0, 1500.0, "Turar Ryskulov 12", "Astana", "010000",
                sharedAgent, 25, 120.0, 60.0
        );

        System.out.println("=== Initial Objects ===");
        System.out.println(apt);
        System.out.println(house);
        System.out.println(penthouse);

        System.out.println("\n=== Aggregation Demo ===");
        sharedAgent.setCommissionRate(5.0);
        sharedAgent.setAgencyName("Prime Estates KZ");
        System.out.println(apt.getAgent());
        System.out.println(house.getAgent());
        System.out.println(penthouse.getAgent());
        System.out.println("\n=== Own methods and composition ===");
        System.out.println("Annual HOA: " + apt.annualHoaCost());
        System.out.println("Land ratio: " + house.landToBuildingRatio());
        System.out.println("Location: " + penthouse.getLocationSummary());Ы

        System.out.println("\n=== Validation Demo ===");
        try {
            new Apartment(-10.0, 1000.0, "Bad St", "Astana", "010000", sharedAgent, 1, 20.0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught: " + ex.getMessage());
        }
    }
}