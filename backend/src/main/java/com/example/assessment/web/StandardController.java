package com.example.assessment.web;

import com.example.assessment.domain.AssessmentStandard;
import com.example.assessment.domain.StandardCategory;
import com.example.assessment.repository.AssessmentStandardRepository;
import com.example.assessment.repository.StandardCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/standards")
@RequiredArgsConstructor
public class StandardController {
    private final StandardCategoryRepository categoryRepo;
    private final AssessmentStandardRepository standardRepo;

    // Categories
    @GetMapping("/categories")
    public List<StandardCategory> categories() {
        return categoryRepo.findAll();
    }

    @PostMapping("/categories")
    public StandardCategory createCategory(@RequestBody StandardCategory c) {
        return categoryRepo.save(c);
    }

    @DeleteMapping("/categories/{id}")
    public void deleteCategory(@PathVariable Long id) {
        categoryRepo.deleteById(id);
    }

    // Standards
    @GetMapping
    public List<AssessmentStandard> list() {
        return standardRepo.findAll();
    }

    @GetMapping("/by-category/{categoryId}")
    public List<AssessmentStandard> byCategory(@PathVariable Long categoryId) {
        return standardRepo.findByCategoryId(categoryId);
    }

    @PostMapping
    public AssessmentStandard create(@RequestBody AssessmentStandard s) {
        return standardRepo.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        standardRepo.deleteById(id);
    }
}

