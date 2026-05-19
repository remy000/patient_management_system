package com.dental.dental_clinic_system.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "patient_Information")
public class PatientInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "patient_generator")
    @SequenceGenerator(
            name = "patient_generator",
            sequenceName = "patient_sequence_name",
            allocationSize = 1
    )
    private int patientId;
    private String surName;
    private String lastName;
    private String address;
    private String city;
    private String phoneNumber;
    private LocalDate birthDate;
    private int age;
    private String sex;
    private String insuranceCover;
    private String insurance;
    private String employedAt;
    private String employerAddress;
    private String officePhone;
    private String profession;
    private String maritalStatus;
    private String nationality;
    private String language;
    private LocalDate registerDate;
    @OneToOne(mappedBy = "patientInfo")
    @JsonManagedReference("patientHistoryReference")
    private PatientHistory patientHistory;
    @OneToOne(mappedBy = "patient")
    @JsonManagedReference("sicknessPatientReference")
    private PatientSickness patientSickness;
    @OneToMany(mappedBy = "patients")
    @JsonManagedReference("patientProgressReference")
    private List<PatientProgress> patientProgress;

    public PatientInfo() {
    }

    public PatientInfo(int patientId, String surName, String lastName, String address, String city, String phoneNumber, LocalDate birthDate, int age, String sex, String insuranceCover, String insurance, String employedAt, String employerAddress, String officePhone, String profession, String maritalStatus, String nationality, String language, LocalDate registerDate, PatientHistory patientHistory, PatientSickness patientSickness, List<PatientProgress> patientProgress) {
        this.patientId = patientId;
        this.surName = surName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.phoneNumber = phoneNumber;
        this.birthDate = birthDate;
        this.age = age;
        this.sex = sex;
        this.insuranceCover = insuranceCover;
        this.insurance = insurance;
        this.employedAt = employedAt;
        this.employerAddress = employerAddress;
        this.officePhone = officePhone;
        this.profession = profession;
        this.maritalStatus = maritalStatus;
        this.nationality = nationality;
        this.language = language;
        this.registerDate = registerDate;
        this.patientHistory = patientHistory;
        this.patientSickness = patientSickness;
        this.patientProgress = patientProgress;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getInsuranceCover() {
        return insuranceCover;
    }

    public void setInsuranceCover(String insuranceCover) {
        this.insuranceCover = insuranceCover;
    }

    public String getInsurance() {
        return insurance;
    }

    public void setInsurance(String insurance) {
        this.insurance = insurance;
    }

    public String getEmployedAt() {
        return employedAt;
    }

    public void setEmployedAt(String employedAt) {
        this.employedAt = employedAt;
    }

    public String getEmployerAddress() {
        return employerAddress;
    }

    public void setEmployerAddress(String employerAddress) {
        this.employerAddress = employerAddress;
    }

    public String getOfficePhone() {
        return officePhone;
    }

    public void setOfficePhone(String officePhone) {
        this.officePhone = officePhone;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getLanguage() {
        return language;
    }

    public LocalDate getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(LocalDate registerDate) {
        this.registerDate = registerDate;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public PatientHistory getPatientHistory() {
        return patientHistory;
    }

    public void setPatientHistory(PatientHistory patientHistory) {
        this.patientHistory = patientHistory;
    }

    public PatientSickness getPatientSickness() {
        return patientSickness;
    }

    public void setPatientSickness(PatientSickness patientSickness) {
        this.patientSickness = patientSickness;
    }

    public List<PatientProgress> getPatientProgress() {
        return patientProgress;
    }

    public void setPatientProgress(List<PatientProgress> patientProgress) {
        this.patientProgress = patientProgress;
    }
}
