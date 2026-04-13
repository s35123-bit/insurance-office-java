public class Policy {

    private String policyNumber;
    private String clientName;
    private double basePremium;
    private int riskLevel;
    private double vehicleValue;
    private boolean hasAlarm;
    private boolean claimFreeClient;

    private static int createdPolicyCount = 0;
    private static final double ADMINISTRATIVE_FEE = 50.0;

    public Policy(String policyNumber, String clientName,
                  double basePremium, int riskLevel,
                  double vehicleValue, boolean hasAlarm,
                  boolean claimFreeClient) {
        this.policyNumber = policyNumber;
        this.clientName = clientName;
        this.basePremium = basePremium;
        this.riskLevel = riskLevel;
        this.vehicleValue = vehicleValue;
        this.hasAlarm = hasAlarm;
        this.claimFreeClient = claimFreeClient;
        createdPolicyCount++;
    }

    public static int getCreatedPolicyCount() {
        return createdPolicyCount;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }
    public String getClientName()   {
        return clientName;
    }
    public double getBasePremium()  {
        return basePremium;
    }
    public int getRiskLevel()       {
        return riskLevel;
    }

    public double calculateFinalPremium() {
        double premium = basePremium + ADMINISTRATIVE_FEE;

        premium += riskLevel * 120;

        if (vehicleValue > 60000) {
            premium += 200;
        }

        if (hasAlarm) {
            premium -= 100;
        }

        if (claimFreeClient) {
            premium *= 0.92;
        }

        if (premium < basePremium) {
            premium = basePremium;
        }

        return Math.round(premium * 100.0) / 100.0;
    }

    public double calculateRenewalPremium() {
        double current = calculateFinalPremium();
        double renewal = current;

        if (riskLevel >= 5)      renewal *= 1.20;
        else if (riskLevel == 4) renewal *= 1.10;

        if (vehicleValue > 60000) renewal += 150;

        if (claimFreeClient) renewal *= 0.92;

        if (hasAlarm) renewal *= 0.95;

        double min = current * 0.90;
        double max = current * 1.25;
        if (renewal < min) renewal = min;
        if (renewal > max) renewal = max;

        return Math.round(renewal * 100.0) / 100.0;
    }

    public String getRiskSummary() {
        String level = switch (riskLevel) {
            case 1, 2 -> "Low risk";
            case 3    -> "Medium risk";
            case 4    -> "High risk";
            default   -> "Very high risk";
        };
        return policyNumber + " | " + clientName + " | " + level
                + " | Premium: " + calculateFinalPremium();
    }

    @Override
    public String toString() {
        return "Policy{number='" + policyNumber
                + "', client='" + clientName
                + "', premium=" + calculateFinalPremium()
                + ", risk=" + riskLevel + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Policy)) return false;
        Policy other = (Policy) obj;
        return policyNumber.equals(other.policyNumber);
    }

    public double getVehicleValue()    {
        return vehicleValue;
    }
    public boolean isHasAlarm()        {
        return hasAlarm;
    }
    public boolean isClaimFreeClient() {
        return claimFreeClient;
    }
}
