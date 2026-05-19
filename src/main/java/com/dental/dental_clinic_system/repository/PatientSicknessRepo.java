package com.dental.dental_clinic_system.repository;


import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.domain.PatientSickness;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientSicknessRepo extends JpaRepository<PatientSickness,Integer> {
    Optional<PatientSickness> findByPatient(PatientInfo patientInfo);
}
