package com.corgi.policyrules.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.corgi.policyrules.api.domain.Applicant;
import com.corgi.policyrules.api.domain.PolicyEvaluationRequest;
import com.corgi.policyrules.api.domain.PolicyType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class PolicyEvaluationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void returnsDecisionAndTriggeredRules() throws Exception {
        PolicyEvaluationRequest request = PolicyEvaluationRequest.builder()
                .policyType(PolicyType.AUTO)
                .applicant(Applicant.builder()
                        .age(22)
                        .creditScore(590)
                        .accidents(2)
                        .zipCode("78701")
                        .build())
                .build();

        mockMvc.perform(post("/api/policies/evaluate")
                        .contentType(java.util.Objects.requireNonNull(MediaType.APPLICATION_JSON))
                        .content(java.util.Objects.requireNonNull(objectMapper.writeValueAsString(request))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.decision").value("INELIGIBLE"))
                .andExpect(jsonPath("$.triggeredRules").isArray());
    }
}
