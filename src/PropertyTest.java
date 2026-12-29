public class PropertyTest {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        Agent agent = new Agent("Dana Sarsen", "Nomad Homes", 4.0);
        Apartment apt = new Apartment(60.0, 1000.0, "Abay 10", "Astana", "010000", agent, 5, 30.0);
        House house = new House(120.0, 1000.0, "Satpayev 5", "Astana", "010000", agent, 300.0);
        Penthouse penthouse = new Penthouse(150.0, 1000.0, "Dostyk 1", "Astana", "010000", agent, 20, 100.0, 40.0);

        check("Apartment overridden price", apt.calculatePrice() == 62500.0);
        check("House overridden price", house.calculatePrice() > 120000.0);
        check("Penthouse inherits getLocationSummary()", penthouse.getLocationSummary().contains("Dostyk 1"));
        check("Penthouse overrides calculatePrice()", penthouse.calculatePrice() > 150000.0 + 20 * 500.0);

        agent.setCommissionRate(6.5);
        check("Aggregation shared state",
                apt.getAgent().getCommissionRate() == 6.5 && house.getAgent().getCommissionRate() == 6.5);
        check("Composition delegation", apt.getLocationSummary().equals("Abay 10, Astana (010000)"));

        Apartment groundApt = new Apartment(40.0, 500.0, "Zero St", "Astana", "010000", agent, 0, 0.0);
        check("Boundary 0 floor & HOA", groundApt.calculatePrice() == 20000.0 && groundApt.annualHoaCost() == 0.0);

        boolean threw = false;
        try {
            new House(-5.0, 1000.0, "Bad St", "Astana", "010000", agent, 200.0);
        } catch (IllegalArgumentException ex) {
            threw = true;
        }
        check("Invalid negative area throws", threw);

        System.out.println("Summary: " + passed + " passed, " + failed + " failed.");
    }
}
