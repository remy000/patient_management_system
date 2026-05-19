package com.dental.dental_clinic_system.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "patient_history")
public class PatientHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "history_generator")
    @SequenceGenerator(
            name = "history_generator",
            sequenceName = "history_sequence_name",
            allocationSize = 1
    )
    private int historyId;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "any_medical_treatment_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "any_medical_treatment_explanation"))
    })
    private HistoryDetail anyMedicalTreatment;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "penicillin_allergic_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "penicillin_allergic_explanation"))
    })
    private HistoryDetail penicillinAllergic;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "problem_with_dental_anesthesia_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "problem_with_dental_anesthesia_explanation"))
    })
    private HistoryDetail problemWithDentalAnesthesia;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "problem_with_certain_type_dental_treatment_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "problem_with_certain_type_dental_treatment_explanation"))
    })
    private HistoryDetail problemWithCertainTypeDentalTreatment;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "severe_dental_extraction_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "severe_dental_extraction_explanation"))
    })
    private HistoryDetail severeDentalExtraction;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "oral_surgery_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "oral_surgery_explanation"))
    })
    private HistoryDetail oralSurgery;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "alignment_or_orthodental_procedure_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "alignment_or_orthodental_procedure_explanation"))
    })
    private HistoryDetail alignmentOrOrthodentalProcedure;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "pregnant_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "pregnant_explanation"))
    })
    private HistoryDetail pregnant;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "smoking_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "smoking_explanation"))
    })
    private HistoryDetail smoking;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "alcohol_drinking_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "alcohol_drinking_explanation"))
    })
    private HistoryDetail alcoholDrinking;

    @OneToOne
    @JoinColumn(name = "patientId")
    @JsonBackReference(value = "patientHistoryReference")
    private PatientInfo patientInfo;


    public PatientHistory() {
    }

    public int getHistoryId() {
        return historyId;
    }

    public void setHistoryId(int historyId) {
        this.historyId = historyId;
    }

    public HistoryDetail getAnyMedicalTreatment() {
        return anyMedicalTreatment;
    }

    public void setAnyMedicalTreatment(HistoryDetail anyMedicalTreatment) {
        this.anyMedicalTreatment = anyMedicalTreatment;
    }

    public HistoryDetail getPenicillinAllergic() {
        return penicillinAllergic;
    }

    public void setPenicillinAllergic(HistoryDetail penicillinAllergic) {
        this.penicillinAllergic = penicillinAllergic;
    }

    public HistoryDetail getProblemWithDentalAnesthesia() {
        return problemWithDentalAnesthesia;
    }

    public void setProblemWithDentalAnesthesia(HistoryDetail problemWithDentalAnesthesia) {
        this.problemWithDentalAnesthesia = problemWithDentalAnesthesia;
    }

    public HistoryDetail getProblemWithCertainTypeDentalTreatment() {
        return problemWithCertainTypeDentalTreatment;
    }

    public void setProblemWithCertainTypeDentalTreatment(HistoryDetail problemWithCertainTypeDentalTreatment) {
        this.problemWithCertainTypeDentalTreatment = problemWithCertainTypeDentalTreatment;
    }

    public HistoryDetail getSevereDentalExtraction() {
        return severeDentalExtraction;
    }

    public void setSevereDentalExtraction(HistoryDetail severeDentalExtraction) {
        this.severeDentalExtraction = severeDentalExtraction;
    }

    public HistoryDetail getOralSurgery() {
        return oralSurgery;
    }

    public void setOralSurgery(HistoryDetail oralSurgery) {
        this.oralSurgery = oralSurgery;
    }

    public HistoryDetail getAlignmentOrOrthodentalProcedure() {
        return alignmentOrOrthodentalProcedure;
    }

    public void setAlignmentOrOrthodentalProcedure(HistoryDetail alignmentOrOrthodentalProcedure) {
        this.alignmentOrOrthodentalProcedure = alignmentOrOrthodentalProcedure;
    }

    public HistoryDetail getPregnant() {
        return pregnant;
    }

    public void setPregnant(HistoryDetail pregnant) {
        this.pregnant = pregnant;
    }

    public HistoryDetail getSmoking() {
        return smoking;
    }

    public void setSmoking(HistoryDetail smoking) {
        this.smoking = smoking;
    }

    public HistoryDetail getAlcoholDrinking() {
        return alcoholDrinking;
    }

    public void setAlcoholDrinking(HistoryDetail alcoholDrinking) {
        this.alcoholDrinking = alcoholDrinking;
    }

    public PatientInfo getPatientInfo() {
        return patientInfo;
    }

    public void setPatientInfo(PatientInfo patientInfo) {
        this.patientInfo = patientInfo;
    }
}
