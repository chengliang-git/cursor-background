package com.example.eval.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "evaluation_item_scores")
public class EvaluationItemScore extends BaseEntity {

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "record_id")
	private EvaluationRecord record;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "standard_item_id")
	private StandardItem standardItem;

	@Column(name = "score", nullable = false)
	private double score; // 评分值，支持负数扣分

	@Column(name = "remark", length = 255)
	private String remark;

	public EvaluationRecord getRecord() {
		return record;
	}

	public void setRecord(EvaluationRecord record) {
		this.record = record;
	}

	public StandardItem getStandardItem() {
		return standardItem;
	}

	public void setStandardItem(StandardItem standardItem) {
		this.standardItem = standardItem;
	}

	public double getScore() {
		return score;
	}

	public void setScore(double score) {
		this.score = score;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
}

