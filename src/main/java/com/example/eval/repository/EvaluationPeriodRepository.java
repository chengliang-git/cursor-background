package com.example.eval.repository;

import com.example.eval.domain.EvaluationPeriod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EvaluationPeriodRepository extends JpaRepository<EvaluationPeriod, Long> {
	Optional<EvaluationPeriod> findByYearAndMonth(Integer year, Integer month);
}

