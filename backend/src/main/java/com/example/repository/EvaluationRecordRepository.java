package com.example.repository;

import com.example.entity.EvaluationRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EvaluationRecordRepository extends JpaRepository<EvaluationRecord, Long> {
    List<EvaluationRecord> findByEmployeeIdAndEvaluationMonth(Long employeeId, LocalDate evaluationMonth);
    
    List<EvaluationRecord> findByEmployeeId(Long employeeId);
    
    @Query("SELECT e FROM EvaluationRecord e WHERE e.employee.department.id = :departmentId AND e.evaluationMonth = :evaluationMonth")
    List<EvaluationRecord> findByDepartmentIdAndEvaluationMonth(@Param("departmentId") Long departmentId, @Param("evaluationMonth") LocalDate evaluationMonth);
    
    @Query("SELECT e FROM EvaluationRecord e WHERE e.employee.id = :employeeId AND e.evaluationMonth = :evaluationMonth")
    List<EvaluationRecord> findByEmployeeIdAndMonth(@Param("employeeId") Long employeeId, @Param("evaluationMonth") LocalDate evaluationMonth);
    
    @Query("SELECT SUM(e.score) FROM EvaluationRecord e WHERE e.employee.id = :employeeId AND e.evaluationMonth = :evaluationMonth")
    Double getTotalScoreByEmployeeAndMonth(@Param("employeeId") Long employeeId, @Param("evaluationMonth") LocalDate evaluationMonth);
}