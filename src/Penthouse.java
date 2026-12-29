public class Penthouse extends Apartment {
    private double terraceAreaSqMeters;

    public Penthouse(double areaSqMeters, double basePricePerSqM,
                     String street, String city, String postalCode,
                     Agent agent, int floor, double monthlyHoaFee,
                     double terraceAreaSqMeters) {
        super(areaSqMeters, basePricePerSqM, street, city, postalCode, agent, floor, monthlyHoaFee);
        if (terraceAreaSqMeters < 0) {
            throw new IllegalArgumentException("Terrace area cannot be negative");
        }
        this.terraceAreaSqMeters = terraceAreaSqMeters;
    }

    public double getTerraceAreaSqMeters() { return terraceAreaSqMeters; }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + (terraceAreaSqMeters * getBasePricePerSqM() * 0.5);
    }

    @Override
    public String describe() {
        return super.describe() + String.format(" | Terrace: %.1f m2", terraceAreaSqMeters);
    }

    @Override
    public String toString() {
        return "Penthouse -> " + super.toString();
    }
}
