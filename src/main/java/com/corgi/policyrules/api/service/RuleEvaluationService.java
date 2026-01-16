package com.corgi.policyrules.api.service;

import com.corgi.policyrules.api.domain.Applicant;
import com.corgi.policyrules.api.domain.PolicyRule;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RuleEvaluationService {

    private final ExpressionParser parser = new SpelExpressionParser();

    public List<PolicyRule> evaluate(Applicant applicant, List<PolicyRule> rules) {
        List<PolicyRule> triggered = new ArrayList<>();
        for (PolicyRule rule : rules) {
            try {
                if (matches(applicant, rule.getCondition())) {
                    triggered.add(rule);
                }
            } catch (Exception ex) {
                log.warn("Skipping rule {} due to invalid expression: {}", rule.getId(), ex.getMessage());
            }
        }
        return triggered;
    }

    boolean matches(Applicant applicant, String conditionExpression) {
        if (conditionExpression == null || conditionExpression.trim().isEmpty()) {
            return false;
        }
        EvaluationContext context = new StandardEvaluationContext(applicant);
        context.setVariable("age", applicant.getAge());
        context.setVariable("creditScore", applicant.getCreditScore());
        context.setVariable("accidents", applicant.getAccidents());
        context.setVariable("zipCode", applicant.getZipCode());

        Boolean result = parser.parseExpression(conditionExpression).getValue(context, Boolean.class);
        return Boolean.TRUE.equals(result);
    }
}
