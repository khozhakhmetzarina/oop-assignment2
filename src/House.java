public class House extends Property {
    private double lotSizeSqMeters;

    public House(double areaSqMeters, double basePricePerSqM,
                 String street, String city, String postalCode,
                 Agent agent, double lotSizeSqMeters) {
        super(areaSqMeters, basePricePerSqM, street, city, postalCode, agent);
        setLotSizeSqMeters(lotSizeSqMeters);
    }

    public double getLotSizeSqMeters() { return lotSizeSqMeters; }

    public void setLotSizeSqMeters(double lotSizeSqMeters) {
        if (lotSizeSqMeters <= 0) {
            throw new IllegalArgumentException("Lot size must be positive");
        }
        this.lotSizeSqMeters = lotSizeSqMeters;
    }

    public double landToBuildingRatio() {
        return lotSizeSqMeters / getAreaSqMeters();
    }

    @Override
    public double calculatePrice() {
        double landValue = calculateBasePrice() * 0.15 * (lotSizeSqMeters / 100.0);
        return super.calculatePrice() + landValue;
    }

    @Override
    public String describe() {
        return super.describe() + String.format(" | Lot: %.1f m2", lotSizeSqMeters);
    }

    @Override
    public String toString() {
        return "House -> " + super.toString();
    }
}
