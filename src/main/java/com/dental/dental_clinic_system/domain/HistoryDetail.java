package com.dental.dental_clinic_system.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class HistoryDetail {
    private String value;
    private  String explanation;

    public HistoryDetail() {
    }
    public HistoryDetail(String value, String explanation) {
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
