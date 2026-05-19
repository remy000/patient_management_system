package com.dental.dental_clinic_system.config;

import com.dental.dental_clinic_system.domain.Staff;
import com.dental.dental_clinic_system.repository.StaffRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserInfoDetailService implements UserDetailsService {
    @Autowired
    private StaffRepo staffRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Staff> user=staffRepo.findByUserName(username);
        user.orElseThrow(()->new UsernameNotFoundException("no User found with" +username));
        return user.map(UserInfoDetails::new).get();
    }
}
