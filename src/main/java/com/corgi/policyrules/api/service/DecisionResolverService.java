package com.corgi.policyrules.api.service;

import com.corgi.policyrules.api.domain.EligibilityDecision;
import com.corgi.policyrules.api.domain.PolicyRule;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DecisionResolverService {

    public EligibilityDecision resolve(List<PolicyRule> triggeredRules) {
        if (triggeredRules == null || triggeredRules.isEmpty()) {
            return EligibilityDecision.ELIGIBLE;
        }

        boolean hasDeny = triggeredRules.stream()
                .anyMatch(rule -> EligibilityDecision.INELIGIBLE.equals(rule.getDecision()));
        if (hasDeny) {
            return EligibilityDecision.INELIGIBLE;
        }

        boolean hasReview = triggeredRules.stream()
                .anyMatch(rule -> EligibilityDecision.REVIEW.equals(rule.getDecision()));
        if (hasReview) {
            return EligibilityDecision.REVIEW;
        }

        return EligibilityDecision.ELIGIBLE;
    }
}
