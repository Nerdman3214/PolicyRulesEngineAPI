package com.corgi.policyrules.api;

import com.corgi.policyrules.api.domain.Applicant;
import com.corgi.policyrules.api.domain.EligibilityDecision;
import com.corgi.policyrules.api.domain.PolicyRule;
import com.corgi.policyrules.api.domain.PolicyType;
import com.corgi.policyrules.api.domain.Severity;
import com.corgi.policyrules.api.service.RuleEvaluationService;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class RuleEvaluationServiceTest {

    private final RuleEvaluationService service = new RuleEvaluationService();

    private PolicyRule rule(String id, String condition) {
        return PolicyRule.builder()
                .id(id)
                .policyType(PolicyType.AUTO)
                .condition(condition)
                .decision(EligibilityDecision.REVIEW)
                .severity(Severity.MEDIUM)
                .message("msg")
                .build();
    }

    @Test
    void triggersMatchingRule() {
        Applicant applicant = Applicant.builder().age(22).creditScore(590).accidents(0).zipCode("78701").build();
        List<PolicyRule> triggered = service.evaluate(applicant, Collections.singletonList(rule("LOW_CREDIT", "creditScore < 600")));
        assertThat(triggered).hasSize(1);
    }

    @Test
    void ignoresNonMatchingRule() {
        Applicant applicant = Applicant.builder().age(30).creditScore(700).accidents(0).zipCode("78701").build();
        List<PolicyRule> triggered = service.evaluate(applicant, Collections.singletonList(rule("LOW_CREDIT", "creditScore < 600")));
        assertThat(triggered).isEmpty();
    }

    @Test
    void safelySkipsInvalidExpression() {
        Applicant applicant = Applicant.builder().age(30).creditScore(700).accidents(0).zipCode("78701").build();
        List<PolicyRule> triggered = service.evaluate(applicant, Arrays.asList(
                rule("BAD_EXPR", "creditScore <<<"),
                rule("GOOD_EXPR", "age > 25")));
        assertThat(triggered).extracting(PolicyRule::getId).containsExactly("GOOD_EXPR");
    }
}
