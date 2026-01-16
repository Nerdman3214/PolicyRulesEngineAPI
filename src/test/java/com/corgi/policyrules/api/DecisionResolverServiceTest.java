package com.corgi.policyrules.api;

import com.corgi.policyrules.api.domain.EligibilityDecision;
import com.corgi.policyrules.api.domain.PolicyRule;
import com.corgi.policyrules.api.domain.PolicyType;
import com.corgi.policyrules.api.domain.Severity;
import com.corgi.policyrules.api.service.DecisionResolverService;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class DecisionResolverServiceTest {

    private final DecisionResolverService service = new DecisionResolverService();

    private PolicyRule rule(EligibilityDecision decision) {
        return PolicyRule.builder()
                .id(decision.name())
                .policyType(PolicyType.AUTO)
                .condition("true")
                .decision(decision)
                .severity(Severity.MEDIUM)
                .message(decision.name())
                .build();
    }

    @Test
    void returnsIneligibleIfAnyRuleDenies() {
        EligibilityDecision decision = service.resolve(java.util.Arrays.asList(
            rule(EligibilityDecision.REVIEW), rule(EligibilityDecision.INELIGIBLE)));
        assertThat(decision).isEqualTo(EligibilityDecision.INELIGIBLE);
    }

    @Test
    void returnsReviewIfNoDenyButReviewExists() {
        EligibilityDecision decision = service.resolve(java.util.Collections.singletonList(rule(EligibilityDecision.REVIEW)));
        assertThat(decision).isEqualTo(EligibilityDecision.REVIEW);
    }

    @Test
    void returnsEligibleWhenNoRules() {
        EligibilityDecision decision = service.resolve(java.util.Collections.emptyList());
        assertThat(decision).isEqualTo(EligibilityDecision.ELIGIBLE);
    }
}
