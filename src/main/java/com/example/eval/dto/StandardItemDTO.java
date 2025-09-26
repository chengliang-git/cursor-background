package com.example.eval.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StandardItemDTO {
	private Long id;

	@NotBlank
	@Size(max = 255)
	private String content;

	private Double referenceValue;

	@NotNull
	private Long categoryId;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getContent() { return content; }
	public void setContent(String content) { this.content = content; }
	public Double getReferenceValue() { return referenceValue; }
	public void setReferenceValue(Double referenceValue) { this.referenceValue = referenceValue; }
	public Long getCategoryId() { return categoryId; }
	public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
}

