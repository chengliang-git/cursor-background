package com.example.eval.web;

import com.example.eval.domain.EvaluationPeriod;
import com.example.eval.dto.EvaluationDtos;
import com.example.eval.service.EvaluationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/evaluations")
public class EvaluationController {

	private final EvaluationService evaluationService;

	public EvaluationController(EvaluationService evaluationService) {
		this.evaluationService = evaluationService;
	}

	@PostMapping("/periods/ensure")
	public EvaluationPeriod ensurePeriod(@Valid @RequestBody EvaluationDtos.PeriodDTO dto) {
		return evaluationService.ensurePeriod(dto.getYear(), dto.getMonth());
	}

	@GetMapping("/periods")
	public List<EvaluationPeriod> listPeriods() {
		return evaluationService.listPeriods();
	}

	@PostMapping("/records")
	public EvaluationDtos.RecordViewDTO upsertRecord(@Valid @RequestBody EvaluationDtos.RecordUpsertDTO dto) {
		return evaluationService.upsertRecord(dto);
	}

	@GetMapping("/records/{recordId}")
	public EvaluationDtos.RecordViewDTO getRecord(@PathVariable Long recordId) {
		return evaluationService.getRecordView(recordId);
	}

	@GetMapping("/periods/{periodId}/records")
	public List<EvaluationDtos.RecordViewDTO> listRecordsByPeriod(@PathVariable Long periodId) {
		return evaluationService.listRecordsByPeriod(periodId);
	}

	@PostMapping("/periods/{periodId}/lock")
	public EvaluationPeriod lockPeriod(@PathVariable Long periodId) {
		return evaluationService.lockPeriod(periodId);
	}

	@GetMapping("/periods/{periodId}/employees/{employeeId}/export")
	public ResponseEntity<byte[]> exportEmployeeCsv(@PathVariable Long periodId, @PathVariable Long employeeId) {
		String csv = evaluationService.exportEmployeeCsv(periodId, employeeId);
		byte[] bytes = csv.getBytes(StandardCharsets.UTF_8);
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=employee-" + employeeId + "-period-" + periodId + ".csv")
				.contentType(new MediaType("text", "csv", StandardCharsets.UTF_8))
				.body(bytes);
	}
}

