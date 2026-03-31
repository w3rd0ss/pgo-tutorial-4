import java.util.Objects;

public class Policy {
    // Instance fields
    private String policyNumber;
    private String clientName;
    private double basePremium;
    private int riskLevel;
    private double vehicleValue;
    private boolean hasAlarm;
    private boolean claimFreeClient;

    // Static fields
    private static int createdPolicyCount = 0;
    private static final double ADMINISTRATIVE_FEE = 50.0;

    // Constructor
    public Policy(String policyNumber, String clientName, double basePremium,
                  int riskLevel, double vehicleValue, boolean hasAlarm, boolean claimFreeClient) {
        this.policyNumber = policyNumber;
        this.clientName = clientName;
        this.basePremium = basePremium;
        this.riskLevel = riskLevel;
        this.vehicleValue = vehicleValue;
        this.hasAlarm = hasAlarm;
        this.claimFreeClient = claimFreeClient;

        createdPolicyCount++;
    }

    public double calculateFinalPremium() {
        double premium = basePremium + ADMINISTRATIVE_FEE;
        premium += (riskLevel * 120.0);
        if (vehicleValue > 60000) {
            premium += 200.0;
        }
        if (hasAlarm) premium -= 50.0;
        if (claimFreeClient) premium *= 0.90;

        return Math.max(premium, basePremium);
    }

    public double calculateRenewalPremium() {
        double currentPremium = calculateFinalPremium();
        double renewal = currentPremium;

        if (riskLevel == 4) renewal *= 1.10;
        else if (riskLevel >= 5) renewal *= 1.20;

        if (vehicleValue > 60000) renewal += 150.0;

        if (claimFreeClient) renewal *= 0.92;
        if (hasAlarm) renewal *= 0.95;

        renewal = Math.max(renewal, currentPremium * 0.90);
        renewal = Math.min(renewal, currentPremium * 1.25);

        return Math.round(renewal * 100.0) / 100.0;
    }

    public static int getCreatedPolicyCount() {
        return createdPolicyCount;
    }

    @Override
    public String toString() {
        return "Policy #" + policyNumber + " [" + clientName + "] - Premium: " + calculateFinalPremium();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Policy policy = (Policy) o;
        return Objects.equals(policyNumber, policy.policyNumber);
    }

    public String getPolicyNumber() { return policyNumber; }
    public String getClientName() { return clientName; }
    public int getRiskLevel() { return riskLevel; }
}
