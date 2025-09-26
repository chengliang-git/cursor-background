package com.example.controller;

import com.example.entity.EvaluationRecord;
import com.example.service.EvaluationRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/records")
@CrossOrigin(origins = "*")
public class EvaluationRecordController {
    
    @Autowired
    private EvaluationRecordService evaluationRecordService;
    
    @GetMapping
    public ResponseEntity<List<EvaluationRecord>> getAllRecords() {
        List<EvaluationRecord> records = evaluationRecordService.getAllRecords();
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EvaluationRecord> getRecordById(@PathVariable Long id) {
        Optional<EvaluationRecord> record = evaluationRecordService.getRecordById(id);
        return record.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<EvaluationRecord> createRecord(@Valid @RequestBody EvaluationRecord record) {
        EvaluationRecord savedRecord = evaluationRecordService.saveRecord(record);
        return ResponseEntity.ok(savedRecord);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<EvaluationRecord> updateRecord(@PathVariable Long id, @Valid @RequestBody EvaluationRecord record) {
        Optional<EvaluationRecord> existingRecord = evaluationRecordService.getRecordById(id);
        if (existingRecord.isPresent()) {
            record.setId(id);
            EvaluationRecord updatedRecord = evaluationRecordService.saveRecord(record);
            return ResponseEntity.ok(updatedRecord);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        evaluationRecordService.deleteRecord(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<EvaluationRecord>> getRecordsByEmployee(@PathVariable Long employeeId) {
        List<EvaluationRecord> records = evaluationRecordService.getRecordsByEmployeeId(employeeId);
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/employee/{employeeId}/month")
    public ResponseEntity<List<EvaluationRecord>> getRecordsByEmployeeAndMonth(
            @PathVariable Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate evaluationMonth) {
        List<EvaluationRecord> records = evaluationRecordService.getRecordsByEmployeeAndMonth(employeeId, evaluationMonth);
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/department/{departmentId}/month")
    public ResponseEntity<List<EvaluationRecord>> getRecordsByDepartmentAndMonth(
            @PathVariable Long departmentId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate evaluationMonth) {
        List<EvaluationRecord> records = evaluationRecordService.getRecordsByDepartmentAndMonth(departmentId, evaluationMonth);
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/employee/{employeeId}/total-score")
    public ResponseEntity<Double> getTotalScoreByEmployeeAndMonth(
            @PathVariable Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate evaluationMonth) {
        Double totalScore = evaluationRecordService.getTotalScoreByEmployeeAndMonth(employeeId, evaluationMonth);
        return ResponseEntity.ok(totalScore);
    }
}