package com.dental.dental_clinic_system.repository;

import com.dental.dental_clinic_system.domain.PatientHistory;
import com.dental.dental_clinic_system.domain.PatientInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientHistoryRepo extends JpaRepository<PatientHistory,Integer> {
    Optional<PatientHistory>findByPatientInfo(PatientInfo patientInfo);
}
