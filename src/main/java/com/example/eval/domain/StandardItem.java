package com.example.eval.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "standard_items")
public class StandardItem extends BaseEntity {

	@Column(name = "content", nullable = false, length = 255)
	private String content; // 标准内容

	@Column(name = "reference_value")
	private Double referenceValue; // 评分参考值

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "category_id")
	private StandardCategory category; // 标准分类

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Double getReferenceValue() {
		return referenceValue;
	}

	public void setReferenceValue(Double referenceValue) {
		this.referenceValue = referenceValue;
	}

	public StandardCategory getCategory() {
		return category;
	}

	public void setCategory(StandardCategory category) {
		this.category = category;
	}
}

