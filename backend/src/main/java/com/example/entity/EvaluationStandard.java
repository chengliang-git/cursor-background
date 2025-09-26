package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "evaluation_standards")
public class EvaluationStandard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "标准分类不能为空")
    @Size(max = 100, message = "标准分类长度不能超过100个字符")
    @Column(nullable = false, length = 100)
    private String category;

    @NotBlank(message = "标准内容不能为空")
    @Size(max = 500, message = "标准内容长度不能超过500个字符")
    @Column(nullable = false, length = 500)
    private String content;

    @Size(max = 1000, message = "评分参考值长度不能超过1000个字符")
    @Column(length = 1000)
    private String referenceValue;

    @NotNull(message = "评分值不能为空")
    @Column(nullable = false)
    private Double scoreValue;

    @Column(name = "is_active")
    private Boolean isActive = true;

    // 构造函数
    public EvaluationStandard() {}

    public EvaluationStandard(String category, String content, String referenceValue, Double scoreValue) {
        this.category = category;
        this.content = content;
        this.referenceValue = referenceValue;
        this.scoreValue = scoreValue;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getReferenceValue() {
        return referenceValue;
    }

    public void setReferenceValue(String referenceValue) {
        this.referenceValue = referenceValue;
    }

    public Double getScoreValue() {
        return scoreValue;
    }

    public void setScoreValue(Double scoreValue) {
        this.scoreValue = scoreValue;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}