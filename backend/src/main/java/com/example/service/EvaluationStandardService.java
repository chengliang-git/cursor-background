package com.example.service;

import com.example.entity.EvaluationStandard;
import com.example.repository.EvaluationStandardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EvaluationStandardService {
    
    @Autowired
    private EvaluationStandardRepository evaluationStandardRepository;
    
    public List<EvaluationStandard> getAllStandards() {
        return evaluationStandardRepository.findAll();
    }
    
    public List<EvaluationStandard> getActiveStandards() {
        return evaluationStandardRepository.findByIsActiveTrue();
    }
    
    public Optional<EvaluationStandard> getStandardById(Long id) {
        return evaluationStandardRepository.findById(id);
    }
    
    public EvaluationStandard saveStandard(EvaluationStandard standard) {
        return evaluationStandardRepository.save(standard);
    }
    
    public void deleteStandard(Long id) {
        evaluationStandardRepository.deleteById(id);
    }
    
    public List<EvaluationStandard> searchStandardsByCategory(String category) {
        return evaluationStandardRepository.findByCategoryContainingIgnoreCase(category);
    }
    
    public List<String> getDistinctCategories() {
        return evaluationStandardRepository.findDistinctCategories();
    }
}