
package com.policy.model;

public record HealthInsurance(
        PolicyDetails details
) implements InsurancePolicy {
}
