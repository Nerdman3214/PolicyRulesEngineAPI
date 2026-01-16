package com.corgi.policyrules.api.domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Applicant {

    @Min(0)
    private int age;

    @Min(0)
    private int creditScore;

    @Min(0)
    private int accidents;

    @NotBlank
    private String zipCode;
}
