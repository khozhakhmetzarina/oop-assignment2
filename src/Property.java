public class Property {
    private static int nextId = 1;

    private final int id;
    private double areaSqMeters;
    private double basePricePerSqM;
    private final Address address;
    private Agent agent;

    public Property(double areaSqMeters, double basePricePerSqM,
                    String street, String city, String postalCode,
                    Agent agent) {
        if (areaSqMeters <= 0) {
            throw new IllegalArgumentException("Area must be positive");
        }
        if (basePricePerSqM <= 0) {
            throw new IllegalArgumentException("Base price per sq.m must be positive");
        }
        if (agent == null) {
            throw new IllegalArgumentException("Agent is required");
        }

        this.id = nextId++;
        this.areaSqMeters = areaSqMeters;
        this.basePricePerSqM = basePricePerSqM;
        this.address = new Address(street, city, postalCode);
        this.agent = agent;
    }

    public int getId() {
        return id;
    }

    public double getAreaSqMeters() {
        return areaSqMeters;
    }

    public double getBasePricePerSqM() {
        return basePricePerSqM;
    }

    public Agent getAgent() {
        return agent;
    }

    public void setAgent(Agent agent) {
        if (agent == null) {
            throw new IllegalArgumentException("Agent cannot be null");
        }
        this.agent = agent;
    }

    public String getLocationSummary() {
        return address.describe();
    }

    protected double calculateBasePrice() {
        return areaSqMeters * basePricePerSqM;
    }

    public double calculatePrice() {
        return calculateBasePrice();
    }

    public String describe() {
        return String.format("Property #%d at %s | Area: %.1f m2 | Agent: %s",
                id, address.describe(), areaSqMeters, agent.toString());
    }

    @Override
    public String toString() {
        return describe() + String.format(" | Price: %.2f", calculatePrice());
    }
}
