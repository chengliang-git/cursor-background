package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "evaluation_records")
public class EvaluationRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "standard_id", nullable = false)
    private EvaluationStandard standard;

    @NotNull(message = "评分值不能为空")
    @Column(nullable = false)
    private Double score;

    @Column(length = 500)
    private String remark;

    @NotNull(message = "考核月份不能为空")
    @Column(nullable = false)
    private LocalDate evaluationMonth;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // 构造函数
    public EvaluationRecord() {}

    public EvaluationRecord(Employee employee, EvaluationStandard standard, Double score, String remark, LocalDate evaluationMonth) {
        this.employee = employee;
        this.standard = standard;
        this.score = score;
        this.remark = remark;
        this.evaluationMonth = evaluationMonth;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public EvaluationStandard getStandard() {
        return standard;
    }

    public void setStandard(EvaluationStandard standard) {
        this.standard = standard;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public LocalDate getEvaluationMonth() {
        return evaluationMonth;
    }

    public void setEvaluationMonth(LocalDate evaluationMonth) {
        this.evaluationMonth = evaluationMonth;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}