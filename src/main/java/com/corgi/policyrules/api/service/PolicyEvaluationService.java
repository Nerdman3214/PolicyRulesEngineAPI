package com.corgi.policyrules.api.service;

import com.corgi.policyrules.api.domain.PolicyEvaluationRequest;
import com.corgi.policyrules.api.domain.PolicyEvaluationResponse;
import com.corgi.policyrules.api.domain.PolicyRule;
import com.corgi.policyrules.api.domain.TriggeredRule;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PolicyEvaluationService {

    private final RuleLoaderService ruleLoaderService;
    private final RuleEvaluationService ruleEvaluationService;
    private final DecisionResolverService decisionResolverService;

    public PolicyEvaluationResponse evaluate(PolicyEvaluationRequest request) {
        List<PolicyRule> rules = ruleLoaderService.loadRules(request.getPolicyType());
        List<PolicyRule> triggeredRules = ruleEvaluationService.evaluate(request.getApplicant(), rules);

        return PolicyEvaluationResponse.builder()
                .decision(decisionResolverService.resolve(triggeredRules))
                .triggeredRules(triggeredRules.stream()
                        .map(rule -> TriggeredRule.builder()
                                .ruleId(rule.getId())
                                .severity(rule.getSeverity())
                                .message(rule.getMessage())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}
