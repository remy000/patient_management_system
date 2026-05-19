package com.dental.dental_clinic_system.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class SicknessDetail {
    private String value;
    private  String explanation;

    public SicknessDetail() {
    }
    public SicknessDetail(String value, String explanation) {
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
