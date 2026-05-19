package com.dental.dental_clinic_system.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "patient_progress")
public class PatientProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "progress_generator")
    @SequenceGenerator(
            name = "progress_generator",
            sequenceName = "patient_sequence_name",
            allocationSize = 1
    )
    private int progressId;
    private LocalDate progressDate;
    private String dentist;
    private float payment;
    private float balance;
    private String cashier;
    private String receipt;
    private String comment;
    private float total;
    @ManyToOne
    @JoinColumn(name = "patientId")
    @JsonBackReference(value = "patientProgressReference")
    private PatientInfo patients;
    @ElementCollection
    @CollectionTable(name = "additional_field", joinColumns = @JoinColumn(name = "progress_id"))
    private List<AdditionalField> additionalFields;

    public PatientProgress() {
    }

    public PatientProgress(int progressId, LocalDate progressDate, String dentist, float payment, float balance, String cashier, String receipt, String comment, float total, PatientInfo patients, List<AdditionalField> additionalFields) {
        this.progressId = progressId;
        this.progressDate = progressDate;
        this.dentist = dentist;
        this.payment = payment;
        this.balance = balance;
        this.cashier = cashier;
        this.receipt = receipt;
        this.comment = comment;
        this.total = total;
        this.patients = patients;
        this.additionalFields = additionalFields;
    }

    public int getProgressId() {
        return progressId;
    }

    public void setProgressId(int progressId) {
        this.progressId = progressId;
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

    public PatientInfo getPatients() {
        return patients;
    }

    public void setPatients(PatientInfo patients) {
        this.patients = patients;
    }

    public List<AdditionalField> getAdditionalFields() {
        return additionalFields;
    }

    public void setAdditionalFields(List<AdditionalField> additionalFields) {
        this.additionalFields = additionalFields;
    }
}
