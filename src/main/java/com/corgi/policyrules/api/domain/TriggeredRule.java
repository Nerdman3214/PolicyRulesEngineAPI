package com.corgi.policyrules.api.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class TriggeredRule {
    private String ruleId;
    private Severity severity;
    private String message;
}
