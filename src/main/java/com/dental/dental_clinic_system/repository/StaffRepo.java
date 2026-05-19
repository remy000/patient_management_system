package com.dental.dental_clinic_system.repository;

import com.dental.dental_clinic_system.domain.Staff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StaffRepo extends JpaRepository<Staff,Integer> {
    Optional<Staff>findByUserName(String useName);
    Staff findByResetToken(String resetToken);
}
