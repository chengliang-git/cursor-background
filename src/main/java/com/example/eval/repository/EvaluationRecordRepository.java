package com.example.eval.repository;

import com.example.eval.domain.Employee;
import com.example.eval.domain.EvaluationPeriod;
import com.example.eval.domain.EvaluationRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EvaluationRecordRepository extends JpaRepository<EvaluationRecord, Long> {
	Optional<EvaluationRecord> findByPeriodAndEmployee(EvaluationPeriod period, Employee employee);
	List<EvaluationRecord> findByPeriod(EvaluationPeriod period);
}

