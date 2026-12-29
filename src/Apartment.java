public class Apartment extends Property {
    private int floor;
    private double monthlyHoaFee;

    public Apartment(double areaSqMeters, double basePricePerSqM,
                     String street, String city, String postalCode,
                     Agent agent, int floor, double monthlyHoaFee) {
        super(areaSqMeters, basePricePerSqM, street, city, postalCode, agent);
        setFloor(floor);
        setMonthlyHoaFee(monthlyHoaFee);
    }

    public int getFloor() {
        return floor;
    }

    public double getMonthlyHoaFee() {
        return monthlyHoaFee;
    }

    public void setFloor(int floor) {
        if (floor < 0) {
            throw new IllegalArgumentException("Floor cannot be negative");
        }
        this.floor = floor;
    }

    public void setMonthlyHoaFee(double monthlyHoaFee) {
        if (monthlyHoaFee < 0) {
            throw new IllegalArgumentException("HOA fee cannot be negative");
        }
        this.monthlyHoaFee = monthlyHoaFee;
    }

    public double annualHoaCost() {
        return monthlyHoaFee * 12.0;
    }

    @Override
    public double calculatePrice() {
        return super.calculatePrice() + floor * 500.0;
    }

    @Override
    public String describe() {
        return super.describe() + String.format(" | Floor: %d | HOA/mo: %.2f", floor, monthlyHoaFee);
    }

    @Override
    public String toString() {
        return "Apartment -> " + super.toString();
    }
}
