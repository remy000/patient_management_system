package com.dental.dental_clinic_system.dto;

public class SicknessDetailDto {
    private String value;        // Yes or No
    private String explanation;  // Explanation if "Yes"

    // Constructors, Getters, and Setters
    public SicknessDetailDto() {}

    public SicknessDetailDto(String value, String explanation) {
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
