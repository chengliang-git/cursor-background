package com.example.eval.repository;

import com.example.eval.domain.EvaluationItemScore;
import com.example.eval.domain.EvaluationRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluationItemScoreRepository extends JpaRepository<EvaluationItemScore, Long> {
	List<EvaluationItemScore> findByRecord(EvaluationRecord record);
}

