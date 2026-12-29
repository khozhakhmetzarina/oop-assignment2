public class Agent {
    private String fullName;
    private String agencyName;
    private double commissionRate;

    public Agent(String fullName, String agencyName, double commissionRate) {
        setFullName(fullName);
        setAgencyName(agencyName);
        setCommissionRate(commissionRate);
    }

    public String getFullName() { return fullName; }
    public String getAgencyName() { return agencyName; }
    public double getCommissionRate() { return commissionRate; }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Agent name is required");
        }
        this.fullName = fullName.trim();
    }

    public void setAgencyName(String agencyName) {
        if (agencyName == null || agencyName.isBlank()) {
            throw new IllegalArgumentException("Agency name is required");
        }
        this.agencyName = agencyName.trim();
    }

    public void setCommissionRate(double commissionRate) {
        if (commissionRate < 0.0 || commissionRate > 20.0) {
            throw new IllegalArgumentException("Commission rate must be between 0 and 20%");
        }
        this.commissionRate = commissionRate;
    }

    @Override
    public String toString() {
        return String.format("%s [%s, %.1f%%]", fullName, agencyName, commissionRate);
    }
}
