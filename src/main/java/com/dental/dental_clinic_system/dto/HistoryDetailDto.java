package com.dental.dental_clinic_system.dto;

public class HistoryDetailDto {
    private String value;        // Yes or No
    private String explanation;  // Explanation if "Yes"

    public HistoryDetailDto() {
    }

    public HistoryDetailDto(String value, String explanation) {
        this.value = value;
        this.explanation = explanation;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
}
