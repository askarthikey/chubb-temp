package insurance_app;

public class ClaimSettlementTask implements Runnable {

    private InsurancePolicy policy;

    public ClaimSettlementTask(InsurancePolicy policy) { this.policy = policy; }

    @Override
    public void run() {
        System.out.println("""

                Processing Claim...
                Policy   : %s
                Customer : %s
                Thread   : %s
                """.formatted(policy.getPolicyNumber(), policy.getCustomerName(), Thread.currentThread().getName()));

        try {
            Thread.sleep(2000);
            System.out.println("Claim Settled Successfully : " + policy.getPolicyNumber());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Claim Processing Interrupted : " + policy.getPolicyNumber());
        }
    }
}