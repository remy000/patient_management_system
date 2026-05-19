package com.dental.dental_clinic_system.domain;

import jakarta.persistence.*;

@Embeddable
public class AdditionalField {
    private String category;
    private String service;
    private float cost;
    private String currency;
    private String customService;
    private String numberOfTooth;

    // Default constructor
    public AdditionalField() {
    }

    // Parameterized constructor
    public AdditionalField(String category, String service, float cost, String currency, String customService, String numberOfTooth) {
        this.category = category;
        this.service = service;
        this.cost = cost;
        this.currency = currency;
        this.customService = customService;
        this.numberOfTooth = numberOfTooth;
    }

    // Getters and Setters
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCustomService() {
        return customService;
    }

    public void setCustomService(String customService) {
        this.customService = customService;
    }

    public String getNumberOfTooth() {
        return numberOfTooth;
    }

    public void setNumberOfTooth(String numberOfTooth) {
        this.numberOfTooth = numberOfTooth;
    }

    // Override toString() method for easier printing of object data
    @Override
    public String toString() {
        return "AdditionalField{" +
                "category='" + category + '\'' +
                ", service='" + service + '\'' +
                ", cost=" + cost +
                ", currency='" + currency + '\'' +
                ", customService='" + customService + '\'' +
                ", numberOfTooth='" + numberOfTooth + '\'' +
                '}';
    }
}
