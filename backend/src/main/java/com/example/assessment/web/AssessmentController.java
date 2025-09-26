package com.example.assessment.web;

import com.example.assessment.domain.MonthlyAssessment;
import com.example.assessment.domain.MonthlyAssessmentDetail;
import com.example.assessment.repository.MonthlyAssessmentDetailRepository;
import com.example.assessment.repository.MonthlyAssessmentRepository;
import com.example.assessment.service.AssessmentService;
import com.example.assessment.web.dto.AssessmentDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/assessments")
@RequiredArgsConstructor
@Validated
public class AssessmentController {

    private final AssessmentService assessmentService;
    private final MonthlyAssessmentRepository assessmentRepository;
    private final MonthlyAssessmentDetailRepository detailRepository;

    @PostMapping
    public MonthlyAssessment save(@RequestBody @Validated AssessmentDtos.SaveAssessmentRequest req) {
        List<AssessmentService.ScoreInput> inputs = req.scores().stream()
                .map(s -> new AssessmentService.ScoreInput(s.standardId(), s.score()))
                .collect(Collectors.toList());
        return assessmentService.saveAssessment(req.employeeId(), req.month(), inputs);
    }

    @GetMapping("/employee/{employeeId}")
    public MonthlyAssessment getByEmployeeAndMonth(@PathVariable Long employeeId, @RequestParam String month) {
        return assessmentRepository.findByEmployeeIdAndMonth(employeeId, month)
                .orElse(null);
    }

    @GetMapping("/employee/{employeeId}/export")
    public ResponseEntity<byte[]> exportEmployeeMonth(@PathVariable Long employeeId, @RequestParam String month) {
        MonthlyAssessment assessment = assessmentRepository.findByEmployeeIdAndMonth(employeeId, month)
                .orElse(null);
        if (assessment == null) {
            return ResponseEntity.notFound().build();
        }
        List<MonthlyAssessmentDetail> details = detailRepository.findByAssessmentId(assessment.getId());

        StringBuilder csv = new StringBuilder();
        csv.append("标准分类,标准内容,参考值,评分值\n");
        for (MonthlyAssessmentDetail d : details) {
            String category = d.getStandard().getCategory().getName();
            String content = d.getStandard().getContent().replace(",", " ");
            Integer ref = d.getStandard().getReferenceScore();
            Integer score = d.getScore();
            csv.append(category).append(',')
                    .append(content).append(',')
                    .append(ref).append(',')
                    .append(score).append('\n');
        }
        csv.append("合计,,,").append(assessment.getTotalScore()).append('\n');

        byte[] data = csv.toString().getBytes(StandardCharsets.UTF_8);
        String filename = ("employee-" + employeeId + "-" + month + ".csv");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                .body(data);
    }
}

