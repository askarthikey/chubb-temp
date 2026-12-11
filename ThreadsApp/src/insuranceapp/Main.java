package insuranceapp;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {

        var executor = Executors.newFixedThreadPool(3);

        var p1 = new InsurancePolicy("INS101", "Rahul Sharma", 45000);
        var p2 = new InsurancePolicy("INS102", "Neha Singh", 85000);
        var p3 = new InsurancePolicy("INS103", "Amit Verma", 120000);
        var p4 = new InsurancePolicy("INS104", "Rohan Mehta", 65000);
        var p5 = new InsurancePolicy("INS105", "Priya Shah", 35000);

        var f1 = executor.submit(new ClaimSettlementTask(p1));
        var f2 = executor.submit(new ClaimSettlementTask(p2));
        var f3 = executor.submit(new ClaimSettlementTask(p3));
        var f4 = executor.submit(new ClaimSettlementTask(p4));
        var f5 = executor.submit(new ClaimSettlementTask(p5));

        executor.shutdown();

        System.out.println("\n========== SETTLEMENT RESULTS ==========");

        System.out.println(f1.get());
        System.out.println(f2.get());
        System.out.println(f3.get());
        System.out.println(f4.get());
        System.out.println(f5.get());

        System.out.println("\nAll Claim Settlements Completed Successfully");
    }
}