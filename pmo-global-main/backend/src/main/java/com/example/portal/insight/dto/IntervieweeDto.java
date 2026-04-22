package com.example.portal.insight.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IntervieweeDto {

    @NotBlank(message = "Interviewee name is required")
    private String name;

    @NotBlank(message = "Interviewee role is required")
    private String role;

    private String company;
}
