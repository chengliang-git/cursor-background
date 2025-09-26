package com.example.controller;

import com.example.entity.EvaluationStandard;
import com.example.service.EvaluationStandardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/standards")
@CrossOrigin(origins = "*")
public class EvaluationStandardController {
    
    @Autowired
    private EvaluationStandardService evaluationStandardService;
    
    @GetMapping
    public ResponseEntity<List<EvaluationStandard>> getAllStandards() {
        List<EvaluationStandard> standards = evaluationStandardService.getAllStandards();
        return ResponseEntity.ok(standards);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<EvaluationStandard>> getActiveStandards() {
        List<EvaluationStandard> standards = evaluationStandardService.getActiveStandards();
        return ResponseEntity.ok(standards);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EvaluationStandard> getStandardById(@PathVariable Long id) {
        Optional<EvaluationStandard> standard = evaluationStandardService.getStandardById(id);
        return standard.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<EvaluationStandard> createStandard(@Valid @RequestBody EvaluationStandard standard) {
        EvaluationStandard savedStandard = evaluationStandardService.saveStandard(standard);
        return ResponseEntity.ok(savedStandard);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<EvaluationStandard> updateStandard(@PathVariable Long id, @Valid @RequestBody EvaluationStandard standard) {
        Optional<EvaluationStandard> existingStandard = evaluationStandardService.getStandardById(id);
        if (existingStandard.isPresent()) {
            standard.setId(id);
            EvaluationStandard updatedStandard = evaluationStandardService.saveStandard(standard);
            return ResponseEntity.ok(updatedStandard);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStandard(@PathVariable Long id) {
        evaluationStandardService.deleteStandard(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<EvaluationStandard>> searchStandards(@RequestParam String category) {
        List<EvaluationStandard> standards = evaluationStandardService.searchStandardsByCategory(category);
        return ResponseEntity.ok(standards);
    }
    
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getDistinctCategories() {
        List<String> categories = evaluationStandardService.getDistinctCategories();
        return ResponseEntity.ok(categories);
    }
}