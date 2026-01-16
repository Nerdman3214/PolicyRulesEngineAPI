package com.corgi.policyrules.api.service;

import com.corgi.policyrules.api.domain.PolicyRule;
import com.corgi.policyrules.api.domain.PolicyType;
import com.corgi.policyrules.api.repository.PolicyRuleRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RuleLoaderService {

    private final PolicyRuleRepository repository;

    public List<PolicyRule> loadRules(PolicyType policyType) {
        return repository.findByPolicyType(policyType);
    }
}
