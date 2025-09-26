package com.example.service;

import com.example.entity.EvaluationRecord;
import com.example.repository.EvaluationRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EvaluationRecordService {
    
    @Autowired
    private EvaluationRecordRepository evaluationRecordRepository;
    
    public List<EvaluationRecord> getAllRecords() {
        return evaluationRecordRepository.findAll();
    }
    
    public Optional<EvaluationRecord> getRecordById(Long id) {
        return evaluationRecordRepository.findById(id);
    }
    
    public EvaluationRecord saveRecord(EvaluationRecord record) {
        return evaluationRecordRepository.save(record);
    }
    
    public void deleteRecord(Long id) {
        evaluationRecordRepository.deleteById(id);
    }
    
    public List<EvaluationRecord> getRecordsByEmployeeId(Long employeeId) {
        return evaluationRecordRepository.findByEmployeeId(employeeId);
    }
    
    public List<EvaluationRecord> getRecordsByEmployeeAndMonth(Long employeeId, LocalDate evaluationMonth) {
        return evaluationRecordRepository.findByEmployeeIdAndEvaluationMonth(employeeId, evaluationMonth);
    }
    
    public List<EvaluationRecord> getRecordsByDepartmentAndMonth(Long departmentId, LocalDate evaluationMonth) {
        return evaluationRecordRepository.findByDepartmentIdAndEvaluationMonth(departmentId, evaluationMonth);
    }
    
    public Double getTotalScoreByEmployeeAndMonth(Long employeeId, LocalDate evaluationMonth) {
        Double totalScore = evaluationRecordRepository.getTotalScoreByEmployeeAndMonth(employeeId, evaluationMonth);
        return totalScore != null ? totalScore : 0.0;
    }
}