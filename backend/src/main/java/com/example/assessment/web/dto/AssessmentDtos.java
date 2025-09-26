package com.example.assessment.web.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class AssessmentDtos {
    public record SaveAssessmentRequest(
            @NotNull Long employeeId,
            @NotBlank String month,
            @NotEmpty List<ScoreItem> scores
    ) {}

    public record ScoreItem(
            @NotNull Long standardId,
            @NotNull Integer score
    ) {}
}

