package com.dental.dental_clinic_system.service;

import com.dental.dental_clinic_system.domain.Staff;
import com.dental.dental_clinic_system.repository.StaffRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StaffService {
    private StaffRepo staffRepo;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public StaffService(StaffRepo staffRepo, PasswordEncoder passwordEncoder) {
        this.staffRepo = staffRepo;
        this.passwordEncoder = passwordEncoder;
    }
    public void saveUser(Staff staff){
        if(staff!=null){
            staff.setPassword(passwordEncoder.encode(staff.getPassword()));
            staffRepo.save(staff);
        }

    }
    public List<Staff>allUsers(){
        return staffRepo.findAll();
    }
    public Staff findUser(int id){
        return staffRepo.findById(id).orElse(null);
    }

    public Staff findByResetToken(String token) {
        return staffRepo.findByResetToken(token);
    }

    public Staff findByUsername(String userName){
        return staffRepo.findByUserName(userName).orElse(null);
    }
    public void changePassword(String userId, String oldPassword, String newPassword) {
        Staff user = staffRepo.findByUserName(userId)
                .orElseThrow();
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new IllegalArgumentException("Old password is incorrect");
        }
        user.setPassword(passwordEncoder.encode(newPassword));

        staffRepo.save(user);
    }
    @Transactional
    public void deleteUser(int id) {
        staffRepo.deleteById(id);
    }

    @Transactional
    public Staff updateUser(int id, Staff updatedStaff) {
        Staff existingStaff = staffRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Staff not found"));

        existingStaff.setFirstName(updatedStaff.getFirstName());
        existingStaff.setLastName(updatedStaff.getLastName());
        existingStaff.setUserName(updatedStaff.getUserName());
        existingStaff.setPhoneNumber(updatedStaff.getPhoneNumber());
        if (updatedStaff.getPassword() != null && !updatedStaff.getPassword().isEmpty()) {
            existingStaff.setPassword(passwordEncoder.encode(updatedStaff.getPassword()));
        }

        return staffRepo.save(existingStaff);
    }
    public void changePassword(String token, String newPassword) {
        Staff user = staffRepo.findByResetToken(token);
        if (user!=null) {
            user.setPassword(passwordEncoder.encode(newPassword));
            user.setResetToken(null);
            user.setResetTokenExpiry(null);
            staffRepo.save(user);

        }
        else {
            System.out.println("Invalid or expired token");
        }

    }
}
