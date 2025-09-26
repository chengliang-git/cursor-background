package com.example.eval.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.List;

public class EvaluationDtos {

	public static class PeriodDTO {
		private Long id;
		@NotNull
		private Integer year;
		@NotNull
		@Min(1)
		@Max(12)
		private Integer month;
		private boolean locked;
		public Long getId() { return id; }
		public void setId(Long id) { this.id = id; }
		public Integer getYear() { return year; }
		public void setYear(Integer year) { this.year = year; }
		public Integer getMonth() { return month; }
		public void setMonth(Integer month) { this.month = month; }
		public boolean isLocked() { return locked; }
		public void setLocked(boolean locked) { this.locked = locked; }
	}

	public static class ItemScoreDTO {
		@NotNull
		private Long standardItemId;
		@NotNull
		private Double score;
		private String remark;
		public Long getStandardItemId() { return standardItemId; }
		public void setStandardItemId(Long standardItemId) { this.standardItemId = standardItemId; }
		public Double getScore() { return score; }
		public void setScore(Double score) { this.score = score; }
		public String getRemark() { return remark; }
		public void setRemark(String remark) { this.remark = remark; }
	}

	public static class RecordUpsertDTO {
		@NotNull
		private Long employeeId;
		@NotNull
		private Long periodId;
		@NotNull
		private List<ItemScoreDTO> items;
		public Long getEmployeeId() { return employeeId; }
		public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
		public Long getPeriodId() { return periodId; }
		public void setPeriodId(Long periodId) { this.periodId = periodId; }
		public List<ItemScoreDTO> getItems() { return items; }
		public void setItems(List<ItemScoreDTO> items) { this.items = items; }
	}

	public static class RecordViewDTO {
		private Long recordId;
		private Long employeeId;
		private String employeeName;
		private Long periodId;
		private Integer year;
		private Integer month;
		private double totalScore;
		private List<ItemScoreDetailDTO> items;
		public Long getRecordId() { return recordId; }
		public void setRecordId(Long recordId) { this.recordId = recordId; }
		public Long getEmployeeId() { return employeeId; }
		public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
		public String getEmployeeName() { return employeeName; }
		public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
		public Long getPeriodId() { return periodId; }
		public void setPeriodId(Long periodId) { this.periodId = periodId; }
		public Integer getYear() { return year; }
		public void setYear(Integer year) { this.year = year; }
		public Integer getMonth() { return month; }
		public void setMonth(Integer month) { this.month = month; }
		public double getTotalScore() { return totalScore; }
		public void setTotalScore(double totalScore) { this.totalScore = totalScore; }
		public List<ItemScoreDetailDTO> getItems() { return items; }
		public void setItems(List<ItemScoreDetailDTO> items) { this.items = items; }
	}

	public static class ItemScoreDetailDTO {
		private Long standardItemId;
		private String categoryName;
		private String content;
		private Double referenceValue;
		private Double score;
		private String remark;
		public Long getStandardItemId() { return standardItemId; }
		public void setStandardItemId(Long standardItemId) { this.standardItemId = standardItemId; }
		public String getCategoryName() { return categoryName; }
		public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
		public String getContent() { return content; }
		public void setContent(String content) { this.content = content; }
		public Double getReferenceValue() { return referenceValue; }
		public void setReferenceValue(Double referenceValue) { this.referenceValue = referenceValue; }
		public Double getScore() { return score; }
		public void setScore(Double score) { this.score = score; }
		public String getRemark() { return remark; }
		public void setRemark(String remark) { this.remark = remark; }
	}
}

