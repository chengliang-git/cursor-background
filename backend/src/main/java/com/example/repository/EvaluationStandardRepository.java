package com.example.repository;

import com.example.entity.EvaluationStandard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvaluationStandardRepository extends JpaRepository<EvaluationStandard, Long> {
    List<EvaluationStandard> findByCategoryContainingIgnoreCase(String category);
    
    List<EvaluationStandard> findByIsActiveTrue();
    
    @Query("SELECT DISTINCT e.category FROM EvaluationStandard e WHERE e.isActive = true")
    List<String> findDistinctCategories();
}