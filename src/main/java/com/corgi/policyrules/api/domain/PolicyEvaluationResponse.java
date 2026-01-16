package com.corgi.policyrules.api.domain;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class PolicyEvaluationResponse {
    private EligibilityDecision decision;
    private List<TriggeredRule> triggeredRules;
}
