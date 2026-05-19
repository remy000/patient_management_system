package com.dental.dental_clinic_system.dto;


public class SicknessDto {
    private int id;
    private int patientId;
    private String names;

    private SicknessDetailDto heartTrouble;
    private SicknessDetailDto highBloodPressure;
    private SicknessDetailDto diabetes;
    private SicknessDetailDto liverDisease;
    private SicknessDetailDto kidneyDisease;
    private SicknessDetailDto venerealDisease;
    private SicknessDetailDto hepatitis;
    private SicknessDetailDto anaemia;
    private SicknessDetailDto ulcers;
    private SicknessDetailDto convulsionsEpilepsy;
    private SicknessDetailDto tuberculosis;
    private SicknessDetailDto glaucom;
    private SicknessDetailDto asthma;
    private SicknessDetailDto athritis;
    private SicknessDetailDto noseBleeding;
    private SicknessDetailDto sinusitis;
    private SicknessDetailDto chemotherapy;
    private SicknessDetailDto radiotherapy;
    private SicknessDetailDto tumour;
    private SicknessDetailDto aids;

    public SicknessDto() {
    }

    public SicknessDto(int id, int patientId, String names, SicknessDetailDto heartTrouble, SicknessDetailDto highBloodPressure, SicknessDetailDto diabetes, SicknessDetailDto liverDisease, SicknessDetailDto kidneyDisease, SicknessDetailDto venerealDisease, SicknessDetailDto hepatitis, SicknessDetailDto anaemia, SicknessDetailDto ulcers, SicknessDetailDto convulsionsEpilepsy, SicknessDetailDto tuberculosis, SicknessDetailDto glaucom, SicknessDetailDto asthma, SicknessDetailDto athritis, SicknessDetailDto noseBleeding, SicknessDetailDto sinusitis, SicknessDetailDto chemotherapy, SicknessDetailDto radiotherapy, SicknessDetailDto tumour, SicknessDetailDto aids) {
        this.id = id;
        this.patientId = patientId;
        this.names = names;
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
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public SicknessDetailDto getHeartTrouble() {
        return heartTrouble;
    }

    public void setHeartTrouble(SicknessDetailDto heartTrouble) {
        this.heartTrouble = heartTrouble;
    }

    public SicknessDetailDto getHighBloodPressure() {
        return highBloodPressure;
    }

    public void setHighBloodPressure(SicknessDetailDto highBloodPressure) {
        this.highBloodPressure = highBloodPressure;
    }

    public SicknessDetailDto getDiabetes() {
        return diabetes;
    }

    public void setDiabetes(SicknessDetailDto diabetes) {
        this.diabetes = diabetes;
    }

    public SicknessDetailDto getLiverDisease() {
        return liverDisease;
    }

    public void setLiverDisease(SicknessDetailDto liverDisease) {
        this.liverDisease = liverDisease;
    }

    public SicknessDetailDto getKidneyDisease() {
        return kidneyDisease;
    }

    public void setKidneyDisease(SicknessDetailDto kidneyDisease) {
        this.kidneyDisease = kidneyDisease;
    }

    public SicknessDetailDto getVenerealDisease() {
        return venerealDisease;
    }

    public void setVenerealDisease(SicknessDetailDto venerealDisease) {
        this.venerealDisease = venerealDisease;
    }

    public SicknessDetailDto getHepatitis() {
        return hepatitis;
    }

    public void setHepatitis(SicknessDetailDto hepatitis) {
        this.hepatitis = hepatitis;
    }

    public SicknessDetailDto getAnaemia() {
        return anaemia;
    }

    public void setAnaemia(SicknessDetailDto anaemia) {
        this.anaemia = anaemia;
    }

    public SicknessDetailDto getUlcers() {
        return ulcers;
    }

    public void setUlcers(SicknessDetailDto ulcers) {
        this.ulcers = ulcers;
    }

    public SicknessDetailDto getConvulsionsEpilepsy() {
        return convulsionsEpilepsy;
    }

    public void setConvulsionsEpilepsy(SicknessDetailDto convulsionsEpilepsy) {
        this.convulsionsEpilepsy = convulsionsEpilepsy;
    }

    public SicknessDetailDto getTuberculosis() {
        return tuberculosis;
    }

    public void setTuberculosis(SicknessDetailDto tuberculosis) {
        this.tuberculosis = tuberculosis;
    }

    public SicknessDetailDto getGlaucom() {
        return glaucom;
    }

    public void setGlaucom(SicknessDetailDto glaucom) {
        this.glaucom = glaucom;
    }

    public SicknessDetailDto getAsthma() {
        return asthma;
    }

    public void setAsthma(SicknessDetailDto asthma) {
        this.asthma = asthma;
    }

    public SicknessDetailDto getAthritis() {
        return athritis;
    }

    public void setAthritis(SicknessDetailDto athritis) {
        this.athritis = athritis;
    }

    public SicknessDetailDto getNoseBleeding() {
        return noseBleeding;
    }

    public void setNoseBleeding(SicknessDetailDto noseBleeding) {
        this.noseBleeding = noseBleeding;
    }

    public SicknessDetailDto getSinusitis() {
        return sinusitis;
    }

    public void setSinusitis(SicknessDetailDto sinusitis) {
        this.sinusitis = sinusitis;
    }

    public SicknessDetailDto getChemotherapy() {
        return chemotherapy;
    }

    public void setChemotherapy(SicknessDetailDto chemotherapy) {
        this.chemotherapy = chemotherapy;
    }

    public SicknessDetailDto getRadiotherapy() {
        return radiotherapy;
    }

    public void setRadiotherapy(SicknessDetailDto radiotherapy) {
        this.radiotherapy = radiotherapy;
    }

    public SicknessDetailDto getTumour() {
        return tumour;
    }

    public void setTumour(SicknessDetailDto tumour) {
        this.tumour = tumour;
    }

    public SicknessDetailDto getAids() {
        return aids;
    }

    public void setAids(SicknessDetailDto aids) {
        this.aids = aids;
    }
}
