package com.dental.dental_clinic_system.dto;
import com.dental.dental_clinic_system.domain.AdditionalField;

import java.time.LocalDate;
import java.util.List;

public class ProgressDto {
    private int progressId;
    private int patientId;
    private String names;
    private LocalDate progressDate;
    private String dentist;
    private float payment;
    private float balance;
    private String cashier;
    private String receipt;
    private String comment;
    private float total;
    private List<AdditionalField> additionalFields;

    public ProgressDto() {
    }

    public ProgressDto(int progressId, int patientId, String names, LocalDate progressDate, String dentist, float payment, float balance, String cashier, String receipt, String comment, float total, List<AdditionalField> additionalFields) {
        this.progressId = progressId;
        this.patientId = patientId;
        this.names = names;
        this.progressDate = progressDate;
        this.dentist = dentist;
        this.payment = payment;
        this.balance = balance;
        this.cashier = cashier;
        this.receipt = receipt;
        this.comment = comment;
        this.total = total;
        this.additionalFields = additionalFields;
    }

    public int getProgressId() {
        return progressId;
    }

    public void setProgressId(int progressId) {
        this.progressId = progressId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getNames() {
        return names;
    }

    public void setNames(String names) {
        this.names = names;
    }

    public LocalDate getProgressDate() {
        return progressDate;
    }

    public void setProgressDate(LocalDate progressDate) {
        this.progressDate = progressDate;
    }

    public String getDentist() {
        return dentist;
    }

    public void setDentist(String dentist) {
        this.dentist = dentist;
    }

    public float getPayment() {
        return payment;
    }

    public void setPayment(float payment) {
        this.payment = payment;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public String getCashier() {
        return cashier;
    }

    public void setCashier(String cashier) {
        this.cashier = cashier;
    }

    public String getReceipt() {
        return receipt;
    }

    public void setReceipt(String receipt) {
        this.receipt = receipt;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public List<AdditionalField> getAdditionalFields() {
        return additionalFields;
    }

    public void setAdditionalFields(List<AdditionalField> additionalFields) {
        this.additionalFields = additionalFields;
    }
}
