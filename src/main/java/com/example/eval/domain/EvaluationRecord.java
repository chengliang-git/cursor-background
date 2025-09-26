package com.example.eval.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "evaluation_records",
		uniqueConstraints = @UniqueConstraint(name = "uk_period_employee", columnNames = {"period_id", "employee_id"}))
public class EvaluationRecord extends BaseEntity {

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "period_id")
	private EvaluationPeriod period;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "employee_id")
	private Employee employee;

	@Column(name = "total_score", nullable = false)
	private double totalScore = 0.0;

	public EvaluationPeriod getPeriod() {
		return period;
	}

	public void setPeriod(EvaluationPeriod period) {
		this.period = period;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	public double getTotalScore() {
		return totalScore;
	}

	public void setTotalScore(double totalScore) {
		this.totalScore = totalScore;
	}
}

