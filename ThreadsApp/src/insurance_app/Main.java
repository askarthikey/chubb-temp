package insurance_app;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        var sc = new Scanner(System.in);

        // Task 2 - Collections

        ArrayList<InsurancePolicy> policies = new ArrayList<>();

        HashMap<String, InsurancePolicy> policyMap = new HashMap<>();

        // Sample Data

        policies.add(new InsurancePolicy("INS101", "Rahul Sharma", "Health", 18000.0, 45000.0, PolicyStatus.ACTIVE, "Pune"));
        policies.add(new InsurancePolicy("INS102", "Neha Singh", "Motor", 25000, 85000, PolicyStatus.ACTIVE, "Mumbai"));
        policies.add(new InsurancePolicy("INS103", "Amit Verma", "Life", 30000, 120000, PolicyStatus.EXPIRED, "Pune"));
        policies.add(new InsurancePolicy("INS104", "Rohan Mehta", "Health", 22000, 65000, PolicyStatus.ACTIVE, "Delhi"));
        policies.add(new InsurancePolicy("INS105", "Priya Shah", "Motor", 17000, 35000, PolicyStatus.ACTIVE, "Pune"));
        policies.add(new InsurancePolicy("INS106", "Karan Gill", "Life", 27000, 150000, PolicyStatus.EXPIRED, "Bengaluru"));
        policies.add(new InsurancePolicy("INS107", "Riya Kapoor", "Health", 15000, 25000, PolicyStatus.ACTIVE, "Pune"));
        policies.add(new InsurancePolicy("INS108", "Arjun Rao", "Motor", 26000, 72000, PolicyStatus.ACTIVE, "Hyderabad"));
        policies.add(new InsurancePolicy("INS109", "Raj Patel", "Health", 29000, 90000, PolicyStatus.ACTIVE, "Pune"));
        policies.add(new InsurancePolicy("INS110", "Simran Kaur", "Life", 31000, 175000, PolicyStatus.ACTIVE, "Chandigarh"));

        policies.forEach(p -> policyMap.put(p.getPolicyNumber(), p));

        // Task 3 - Display All Policies

        System.out.println("\n========== ALL POLICIES ==========");
        policies.forEach(System.out::println);

        // Task 4 - Search Policy

        System.out.print("\nEnter Policy Number: ");
        var policyNumber = sc.nextLine();

        var policy = policyMap.get(policyNumber);

        if (policy != null) System.out.println("Policy Found\n" + policy);
        else System.out.println("Policy Not Found");

        // Task 5A - Active Policies

        System.out.println("\n========== ACTIVE POLICIES ==========");
        policies.stream().filter(p -> p.getStatus() == PolicyStatus.ACTIVE).forEach(System.out::println);

        // Task 5B - Premium Greater Than 20000

        System.out.println("\n========== PREMIUM > 20000 ==========");
        policies.stream().filter(p -> p.getPremiumAmount() > 20000).forEach(System.out::println);

        // Task 5C - Customers From Pune

        System.out.println("\n========== CUSTOMERS FROM PUNE ==========");
        policies.stream().filter(p -> p.getCity().equalsIgnoreCase("Pune")).map(InsurancePolicy::getCustomerName).forEach(System.out::println);

        // Task 5D - Sort Premium Descending

        System.out.println("\n========== PREMIUM SORTING ==========");
        policies.stream().sorted(Comparator.comparingDouble(InsurancePolicy::getPremiumAmount).reversed()).forEach(System.out::println);

        // Task 5E - Total Premium

        var totalPremium = policies.stream().mapToDouble(InsurancePolicy::getPremiumAmount).sum();
        System.out.println("\nTotal Premium Collection: " + totalPremium);

        // Task 5F - Average Claim

        var averageClaim = policies.stream().mapToDouble(InsurancePolicy::getClaimAmount).average().orElse(0);
        System.out.println("Average Claim Amount: " + averageClaim);

        // Task 5G - Count Active Policies

        var activeCount = policies.stream().filter(p -> p.getStatus() == PolicyStatus.ACTIVE).count();
        System.out.println("Active Policies Count: " + activeCount);

        // Task 5H - Highest Claim

        var highestClaim = policies.stream().max(Comparator.comparingDouble(InsurancePolicy::getClaimAmount)).orElseThrow();
        System.out.println("\n========== HIGHEST CLAIM ==========");
        System.out.println(highestClaim);

        // Task 5I - Names Starting With R

        System.out.println("\n========== CUSTOMERS STARTING WITH R ==========");
        policies.stream().filter(p -> p.getCustomerName().startsWith("R")).map(InsurancePolicy::getCustomerName).forEach(System.out::println);

        // Task 5J - Group By Policy Type

        System.out.println("\n========== GROUP BY POLICY TYPE ==========");

        var groupedPolicies = policies.stream().collect(Collectors.groupingBy(InsurancePolicy::getPolicyType));

        groupedPolicies.forEach((type, list) -> {
            System.out.println("\n" + type);
            list.forEach(p -> System.out.println(p.getPolicyNumber() + " - " + p.getCustomerName()));
        });

        // Task 6 & 7 - Thread Pool

        System.out.println("\n========== CLAIM SETTLEMENT ==========");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        policies.forEach(p -> executor.submit(new ClaimSettlementTask(p)));

        executor.shutdown();

        try {
            if (executor.awaitTermination(1, TimeUnit.MINUTES))
                System.out.println("\nAll Claim Settlements Completed Successfully");
            else {
                System.out.println("Claim Settlement Timeout");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        sc.close();
    }
}