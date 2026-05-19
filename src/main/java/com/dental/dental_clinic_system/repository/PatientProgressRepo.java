package com.dental.dental_clinic_system.repository;

import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.domain.PatientProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientProgressRepo extends JpaRepository<PatientProgress,Integer> {
    List<PatientProgress> findByPatients(PatientInfo patient);
}
