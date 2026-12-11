
package com.policy.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.policy.exception.DuplicatePolicyException;
import com.policy.exception.PolicyNotFoundException;
import com.policy.model.HealthInsurance;
import com.policy.model.InsurancePolicy;
import com.policy.model.LifeInsurance;
import com.policy.model.PolicyDetails;
import com.policy.model.PolicyStatus;

public class InsuranceServiceImpl implements InsuranceService {

    private final Map<Integer, InsurancePolicy> policies = new HashMap<>();

    public InsuranceServiceImpl() {
        preloadPolicies();
    }

    private void preloadPolicies() {

        var policy1 = new PolicyDetails(
                101, "Apoorva Sai", "LIC",
                "Term Life", 15000, PolicyStatus.ACTIVE
        );

        var policy2 = new PolicyDetails(
                102, "Karthikey", "Chubb",
                "Family Health", 12000, PolicyStatus.ACTIVE
        );

        var policy3 = new PolicyDetails(
                103, "Amit", "Star Health",
                "Individual Health", 10000, PolicyStatus.PENDING
        );

        policies.put(101, new HealthInsurance(policy1));
        policies.put(102, new LifeInsurance(policy2));
        policies.put(103, new HealthInsurance(policy3));
    }

    @Override
    public void addPolicy(InsurancePolicy policy)
            throws DuplicatePolicyException {

        int policyNumber = policy.details().policyNumber();

        if (policies.containsKey(policyNumber)) {
            throw new DuplicatePolicyException(
                    "Policy number already exists!"
            );
        }

        policies.put(policyNumber, policy);
    }

    @Override
    public Optional<InsurancePolicy> findPolicyByNumber(int policyNumber)
            throws PolicyNotFoundException {

        var policy = Optional.ofNullable(policies.get(policyNumber));

        if (policy.isEmpty()) {
            throw new PolicyNotFoundException("Policy not found!");
        }

        return policy;
    }

    @Override
    public List<InsurancePolicy> getAllPolicies() {

        return policies.values()
                .stream()
                .toList();
    }

    @Override
    public List<InsurancePolicy> getHealthPolicies() {

        return policies.values()
                .stream()
                .filter(policy -> policy instanceof HealthInsurance)
                .toList();
    }

    @Override
    public List<InsurancePolicy> getLifePolicies() {

        return policies.values()
                .stream()
                .filter(policy -> policy instanceof LifeInsurance)
                .toList();
    }
}
