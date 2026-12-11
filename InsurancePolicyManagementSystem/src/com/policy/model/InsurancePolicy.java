
package com.policy.model;

public sealed interface InsurancePolicy
        permits HealthInsurance, LifeInsurance {

    PolicyDetails details();
}
