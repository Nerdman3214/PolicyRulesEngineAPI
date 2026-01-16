package com.corgi.policyrules.api.controller;

import com.corgi.policyrules.api.domain.PolicyEvaluationRequest;
import com.corgi.policyrules.api.domain.PolicyEvaluationResponse;
import com.corgi.policyrules.api.service.PolicyEvaluationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/policies")
@RequiredArgsConstructor
public class PolicyEvaluationController {

    private final PolicyEvaluationService policyEvaluationService;

    @PostMapping("/evaluate")
    public ResponseEntity<PolicyEvaluationResponse> evaluate(@Valid @RequestBody PolicyEvaluationRequest request) {
        return ResponseEntity.ok(policyEvaluationService.evaluate(request));
    }
}
