import java.util.ArrayList;

public class InsuranceOffice {

    private String name;
    private ArrayList<Policy> policies;

    public InsuranceOffice(String name) {
        this.name = name;
        this.policies = new ArrayList<>();
    }

    public void addPolicy(Policy policy) {
        policies.add(policy);
    }

    public double calculateTotalPremium() {
        double total = 0;
        for (Policy p : policies) {
            total += p.calculateFinalPremium();
        }
        return total;
    }

    public double calculateTotalRenewalForecast() {
        double total = 0;
        for (Policy p : policies) {
            total += p.calculateRenewalPremium();
        }
        return total;
    }

    public long countHighRiskPolicies() {
        long count = 0;
        for (Policy p : policies) {
            if (p.getRiskLevel() >= 4) count++;
        }
        return count;
    }

    public Policy findByNumber(String policyNumber) {
        for (Policy p : policies) {
            if (p.getPolicyNumber().equals(policyNumber)) {
                return p;
            }
        }
        return null;
    }

    public void printCheaperThan(double threshold) {
        System.out.println("Policies cheaper than " + threshold + ":");
        for (Policy p : policies) {
            if (p.calculateFinalPremium() < threshold) {
                System.out.println("  " + p);
            }
        }
    }

    public void printReport() {
        System.out.println("=== " + name + " — Policy Report ===");
        for (Policy p : policies) {
            System.out.println(p.getRiskSummary());
        }
        System.out.println("Total policies: " + policies.size());
        System.out.println("Total premium: " + calculateTotalPremium());
        System.out.println("=====================================");
    }
}
