package insuranceapp;

import java.util.concurrent.Callable;

public class ClaimSettlementTask implements Callable<String> {

    private InsurancePolicy policy;

    public ClaimSettlementTask(InsurancePolicy policy) { this.policy = policy; }

    @Override
    public String call() throws Exception {

        System.out.println("""

                Processing Claim...
                Policy   : %s
                Customer : %s
                Claim    : %.2f
                Thread   : %s
                """.formatted(policy.getPolicyNumber(), policy.getCustomerName(),
                policy.getClaimAmount(), Thread.currentThread().getName()));

        Thread.sleep(2000);

        return "Claim Settled Successfully : " + policy.getPolicyNumber();
    }
}