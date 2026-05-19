package com.dental.dental_clinic_system.dto;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;

public class HistoryDto {
    private int historyId;
    private int patientId;
    private String names;
    private HistoryDetailDto anyMedicalTreatment;
    private HistoryDetailDto penicillinAllergic;
    private HistoryDetailDto problemWithDentalAnesthesia;
    private HistoryDetailDto problemWithCertainTypeDentalTreatment;
    private HistoryDetailDto severeDentalExtraction;
    private HistoryDetailDto oralSurgery;
    private HistoryDetailDto alignmentOrOrthodentalProcedure;
    private HistoryDetailDto pregnant;
    private HistoryDetailDto smoking;
    private HistoryDetailDto alcoholDrinking;

    public HistoryDto() {
    }

    public HistoryDto(int historyId, int patientId, String names, HistoryDetailDto anyMedicalTreatment, HistoryDetailDto penicillinAllergic, HistoryDetailDto problemWithDentalAnesthesia, HistoryDetailDto problemWithCertainTypeDentalTreatment, HistoryDetailDto severeDentalExtraction, HistoryDetailDto oralSurgery, HistoryDetailDto alignmentOrOrthodentalProcedure, HistoryDetailDto pregnant, HistoryDetailDto smoking, HistoryDetailDto alcoholDrinking) {
        this.historyId = historyId;
        this.patientId = patientId;
        this.names = names;
        this.anyMedicalTreatment = anyMedicalTreatment;
        this.penicillinAllergic = penicillinAllergic;
        this.problemWithDentalAnesthesia = problemWithDentalAnesthesia;
        this.problemWithCertainTypeDentalTreatment = problemWithCertainTypeDentalTreatment;
        this.severeDentalExtraction = severeDentalExtraction;
        this.oralSurgery = oralSurgery;
        this.alignmentOrOrthodentalProcedure = alignmentOrOrthodentalProcedure;
        this.pregnant = pregnant;
        this.smoking = smoking;
        this.alcoholDrinking = alcoholDrinking;
    }

    public int getHistoryId() {
        return historyId;
    }

    public void setHistoryId(int historyId) {
        this.historyId = historyId;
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

    public HistoryDetailDto getAnyMedicalTreatment() {
        return anyMedicalTreatment;
    }

    public void setAnyMedicalTreatment(HistoryDetailDto anyMedicalTreatment) {
        this.anyMedicalTreatment = anyMedicalTreatment;
    }

    public HistoryDetailDto getPenicillinAllergic() {
        return penicillinAllergic;
    }

    public void setPenicillinAllergic(HistoryDetailDto penicillinAllergic) {
        this.penicillinAllergic = penicillinAllergic;
    }

    public HistoryDetailDto getProblemWithDentalAnesthesia() {
        return problemWithDentalAnesthesia;
    }

    public void setProblemWithDentalAnesthesia(HistoryDetailDto problemWithDentalAnesthesia) {
        this.problemWithDentalAnesthesia = problemWithDentalAnesthesia;
    }

    public HistoryDetailDto getProblemWithCertainTypeDentalTreatment() {
        return problemWithCertainTypeDentalTreatment;
    }

    public void setProblemWithCertainTypeDentalTreatment(HistoryDetailDto problemWithCertainTypeDentalTreatment) {
        this.problemWithCertainTypeDentalTreatment = problemWithCertainTypeDentalTreatment;
    }

    public HistoryDetailDto getSevereDentalExtraction() {
        return severeDentalExtraction;
    }

    public void setSevereDentalExtraction(HistoryDetailDto severeDentalExtraction) {
        this.severeDentalExtraction = severeDentalExtraction;
    }

    public HistoryDetailDto getOralSurgery() {
        return oralSurgery;
    }

    public void setOralSurgery(HistoryDetailDto oralSurgery) {
        this.oralSurgery = oralSurgery;
    }

    public HistoryDetailDto getAlignmentOrOrthodentalProcedure() {
        return alignmentOrOrthodentalProcedure;
    }

    public void setAlignmentOrOrthodentalProcedure(HistoryDetailDto alignmentOrOrthodentalProcedure) {
        this.alignmentOrOrthodentalProcedure = alignmentOrOrthodentalProcedure;
    }

    public HistoryDetailDto getPregnant() {
        return pregnant;
    }

    public void setPregnant(HistoryDetailDto pregnant) {
        this.pregnant = pregnant;
    }

    public HistoryDetailDto getSmoking() {
        return smoking;
    }

    public void setSmoking(HistoryDetailDto smoking) {
        this.smoking = smoking;
    }

    public HistoryDetailDto getAlcoholDrinking() {
        return alcoholDrinking;
    }

    public void setAlcoholDrinking(HistoryDetailDto alcoholDrinking) {
        this.alcoholDrinking = alcoholDrinking;
    }
}
