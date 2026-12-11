
package com.policy.service;

import java.util.List;
import java.util.Optional;

import com.policy.exception.DuplicatePolicyException;
import com.policy.exception.PolicyNotFoundException;
import com.policy.model.InsurancePolicy;

public interface InsuranceService {

    void addPolicy(InsurancePolicy policy)
            throws DuplicatePolicyException;

    Optional<InsurancePolicy> findPolicyByNumber(int policyNumber)
            throws PolicyNotFoundException;

    List<InsurancePolicy> getAllPolicies();

    List<InsurancePolicy> getHealthPolicies();

    List<InsurancePolicy> getLifePolicies();
}
