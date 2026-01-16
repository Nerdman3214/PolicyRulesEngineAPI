package com.corgi.policyrules.api.repository;

import com.corgi.policyrules.api.domain.PolicyRule;
import com.corgi.policyrules.api.domain.PolicyType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRuleRepository extends JpaRepository<PolicyRule, String> {
    List<PolicyRule> findByPolicyType(PolicyType policyType);
}
