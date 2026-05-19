package com.dental.dental_clinic_system.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table
public class PatientSickness {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sickness_generator")
    @SequenceGenerator(
            name = "sickness_generator",
            sequenceName = "sickness_sequence_name",
            allocationSize = 1
    )
    private int id;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "heart_trouble_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "heart_trouble_explanation"))
    })
    private SicknessDetail heartTrouble;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "high_blood_pressure_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "high_blood_pressure_explanation"))
    })
    private SicknessDetail highBloodPressure;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "diabetes_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "diabetes_explanation"))
    })
    private SicknessDetail diabetes;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "liver_disease_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "liver_disease_explanation"))
    })
    private SicknessDetail liverDisease;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "kidney_disease_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "kidney_disease_explanation"))
    })
    private SicknessDetail kidneyDisease;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "venereal_disease_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "venereal_disease_explanation"))
    })
    private SicknessDetail venerealDisease;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "hepatitis_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "hepatitis_explanation"))
    })
    private SicknessDetail hepatitis;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "anaemia_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "anaemia_explanation"))
    })
    private SicknessDetail anaemia;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "ulcers_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "ulcers_explanation"))
    })
    private SicknessDetail ulcers;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "convulsions_epilepsy_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "convulsions_epilepsy_explanation"))
    })
    private SicknessDetail convulsionsEpilepsy;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "tuberculosis_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "tuberculosis_explanation"))
    })
    private SicknessDetail tuberculosis;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "glaucom_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "glaucom_explanation"))
    })
    private SicknessDetail glaucom;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "asthma_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "asthma_explanation"))
    })
    private SicknessDetail asthma;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "arthritis_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "arthritis_explanation"))
    })
    private SicknessDetail athritis;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "nose_bleeding_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "nose_bleeding_explanation"))
    })
    private SicknessDetail noseBleeding;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "sinusitis_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "sinusitis_explanation"))
    })
    private SicknessDetail sinusitis;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "chemotherapy_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "chemotherapy_explanation"))
    })
    private SicknessDetail chemotherapy;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "radiotherapy_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "radiotherapy_explanation"))
    })
    private SicknessDetail radiotherapy;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "tumour_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "tumour_explanation"))
    })
    private SicknessDetail tumour;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "value", column = @Column(name = "aids_value")),
            @AttributeOverride(name = "explanation", column = @Column(name = "aids_explanation"))
    })
    private SicknessDetail aids;

    @OneToOne
    @JoinColumn(name = "patientId")
    @JsonBackReference(value = "sicknessPatientReference")
    private PatientInfo patient;

    public PatientSickness() {
    }
    public PatientSickness(int id, SicknessDetail heartTrouble, SicknessDetail highBloodPressure, SicknessDetail diabetes, SicknessDetail liverDisease, SicknessDetail kidneyDisease, SicknessDetail venerealDisease, SicknessDetail hepatitis, SicknessDetail anaemia, SicknessDetail ulcers, SicknessDetail convulsionsEpilepsy, SicknessDetail tuberculosis, SicknessDetail glaucom, SicknessDetail asthma, SicknessDetail athritis, SicknessDetail noseBleeding, SicknessDetail sinusitis, SicknessDetail chemotherapy, SicknessDetail radiotherapy, SicknessDetail tumour, SicknessDetail aids, PatientInfo patient) {
        this.id = id;
        this.heartTrouble = heartTrouble;
        this.highBloodPressure = highBloodPressure;
        this.diabetes = diabetes;
        this.liverDisease = liverDisease;
        this.kidneyDisease = kidneyDisease;
        this.venerealDisease = venerealDisease;
        this.hepatitis = hepatitis;
        this.anaemia = anaemia;
        this.ulcers = ulcers;
        this.convulsionsEpilepsy = convulsionsEpilepsy;
        this.tuberculosis = tuberculosis;
        this.glaucom = glaucom;
        this.asthma = asthma;
        this.athritis = athritis;
        this.noseBleeding = noseBleeding;
        this.sinusitis = sinusitis;
        this.chemotherapy = chemotherapy;
        this.radiotherapy = radiotherapy;
        this.tumour = tumour;
        this.aids = aids;
        this.patient = patient;
    }
    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public SicknessDetail getHeartTrouble() {
        return heartTrouble;
    }

    public void setHeartTrouble(SicknessDetail heartTrouble) {
        this.heartTrouble = heartTrouble;
    }

    public SicknessDetail getHighBloodPressure() {
        return highBloodPressure;
    }

    public void setHighBloodPressure(SicknessDetail highBloodPressure) {
        this.highBloodPressure = highBloodPressure;
    }

    public SicknessDetail getDiabetes() {
        return diabetes;
    }

    public void setDiabetes(SicknessDetail diabetes) {
        this.diabetes = diabetes;
    }

    public SicknessDetail getLiverDisease() {
        return liverDisease;
    }

    public void setLiverDisease(SicknessDetail liverDisease) {
        this.liverDisease = liverDisease;
    }

    public SicknessDetail getKidneyDisease() {
        return kidneyDisease;
    }

    public void setKidneyDisease(SicknessDetail kidneyDisease) {
        this.kidneyDisease = kidneyDisease;
    }

    public SicknessDetail getVenerealDisease() {
        return venerealDisease;
    }

    public void setVenerealDisease(SicknessDetail venerealDisease) {
        this.venerealDisease = venerealDisease;
    }

    public SicknessDetail getHepatitis() {
        return hepatitis;
    }

    public void setHepatitis(SicknessDetail hepatitis) {
        this.hepatitis = hepatitis;
    }

    public SicknessDetail getAnaemia() {
        return anaemia;
    }

    public void setAnaemia(SicknessDetail anaemia) {
        this.anaemia = anaemia;
    }

    public SicknessDetail getUlcers() {
        return ulcers;
    }

    public void setUlcers(SicknessDetail ulcers) {
        this.ulcers = ulcers;
    }

    public SicknessDetail getConvulsionsEpilepsy() {
        return convulsionsEpilepsy;
    }

    public void setConvulsionsEpilepsy(SicknessDetail convulsionsEpilepsy) {
        this.convulsionsEpilepsy = convulsionsEpilepsy;
    }

    public SicknessDetail getTuberculosis() {
        return tuberculosis;
    }

    public void setTuberculosis(SicknessDetail tuberculosis) {
        this.tuberculosis = tuberculosis;
    }

    public SicknessDetail getGlaucom() {
        return glaucom;
    }

    public void setGlaucom(SicknessDetail glaucom) {
        this.glaucom = glaucom;
    }

    public SicknessDetail getAsthma() {
        return asthma;
    }

    public void setAsthma(SicknessDetail asthma) {
        this.asthma = asthma;
    }

    public SicknessDetail getAthritis() {
        return athritis;
    }

    public void setAthritis(SicknessDetail athritis) {
        this.athritis = athritis;
    }

    public SicknessDetail getNoseBleeding() {
        return noseBleeding;
    }

    public void setNoseBleeding(SicknessDetail noseBleeding) {
        this.noseBleeding = noseBleeding;
    }

    public SicknessDetail getSinusitis() {
        return sinusitis;
    }

    public void setSinusitis(SicknessDetail sinusitis) {
        this.sinusitis = sinusitis;
    }

    public SicknessDetail getChemotherapy() {
        return chemotherapy;
    }

    public void setChemotherapy(SicknessDetail chemotherapy) {
        this.chemotherapy = chemotherapy;
    }

    public SicknessDetail getRadiotherapy() {
        return radiotherapy;
    }

    public void setRadiotherapy(SicknessDetail radiotherapy) {
        this.radiotherapy = radiotherapy;
    }

    public SicknessDetail getTumour() {
        return tumour;
    }

    public void setTumour(SicknessDetail tumour) {
        this.tumour = tumour;
    }

    public SicknessDetail getAids() {
        return aids;
    }

    public void setAids(SicknessDetail aids) {
        this.aids = aids;
    }

    public PatientInfo getPatient() {
        return patient;
    }

    public void setPatient(PatientInfo patient) {
        this.patient = patient;
    }
}
