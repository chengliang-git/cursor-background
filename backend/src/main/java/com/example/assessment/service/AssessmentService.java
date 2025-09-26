package com.example.assessment.service;

import com.example.assessment.domain.*;
import com.example.assessment.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssessmentService {

    private final MonthlyAssessmentRepository assessmentRepository;
    private final MonthlyAssessmentDetailRepository detailRepository;
    private final EmployeeRepository employeeRepository;
    private final AssessmentStandardRepository standardRepository;

    @Transactional
    public MonthlyAssessment saveAssessment(Long employeeId, String month, List<ScoreInput> scores) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

        MonthlyAssessment assessment = assessmentRepository
                .findByEmployeeIdAndMonth(employeeId, month)
                .orElse(MonthlyAssessment.builder()
                        .employee(employee)
                        .month(month)
                        .totalScore(0)
                        .build());

        // Clear old details if exists
        if (assessment.getId() != null) {
            detailRepository.deleteAll(detailRepository.findByAssessmentId(assessment.getId()));
        }

        int total = 0;
        assessment = assessmentRepository.save(assessment);

        for (ScoreInput input : scores) {
            AssessmentStandard std = standardRepository.findById(input.standardId())
                    .orElseThrow(() -> new IllegalArgumentException("Standard not found: " + input.standardId()));
            MonthlyAssessmentDetail detail = MonthlyAssessmentDetail.builder()
                    .assessment(assessment)
                    .standard(std)
                    .score(input.score())
                    .build();
            detailRepository.save(detail);
            total += input.score();
        }

        assessment.setTotalScore(total);
        return assessmentRepository.save(assessment);
    }

    public record ScoreInput(Long standardId, Integer score) {}
}

