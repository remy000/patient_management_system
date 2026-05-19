package com.dental.dental_clinic_system.controller;
import com.dental.dental_clinic_system.domain.Staff;
import com.dental.dental_clinic_system.service.EmailService;
import com.dental.dental_clinic_system.service.JwtService;
import com.dental.dental_clinic_system.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@RestController
@RequestMapping("/staff")
public class StaffController {
    private final StaffService staffService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final Map<String, String> verificationCodes = new ConcurrentHashMap<>();

    @Autowired
    public StaffController(StaffService staffService, AuthenticationManager authenticationManager, JwtService jwtService, PasswordEncoder passwordEncoder, EmailService emailService) {
        this.staffService = staffService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @PostMapping("/register")
    public ResponseEntity<?>signUp(@RequestBody Staff staff){
        if(staff!=null){
            Staff user=staffService.findUser(staff.getStaffId());
            if(user==null) {
                staffService.saveUser(staff);
                return new ResponseEntity<>("userSaved", HttpStatus.OK);
            }
            else{
                return new ResponseEntity<>("User already exist",HttpStatus.FOUND);
            }
        }
        return new ResponseEntity<>("user is null",HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @PostMapping(value="/authentication/init", consumes = "application/json")
    public ResponseEntity<?> initiateLogin(@RequestBody Staff staff) {
        Staff user = staffService.findByUsername(staff.getUserName());
        if (user == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");

        try {
            String email=user.getEmail();
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(staff.getUserName(), staff.getPassword()));
            if (authentication.isAuthenticated()) {
                // Generate and send verification code
                String code = String.valueOf(new Random().nextInt(899999) + 100000); // 6-digit code
                verificationCodes.put(staff.getUserName(), code);

                // Simulate email sending (replace with actual email service)
                String text="Verification code for " + staff.getUserName() + ": " + code;
                String subject = "Verification Code";
                emailService.sendingEmails(email,subject,text);

                return ResponseEntity.ok("Verification code sent to your email");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Authentication failed");
    }
    @PostMapping("/authentication/verify")
    public ResponseEntity<?> verifyCodeAndGetToken(@RequestParam String username, @RequestParam String code) {
        String expectedCode = verificationCodes.get(username);
        if (expectedCode != null && expectedCode.equals(code)) {
            Staff user = staffService.findByUsername(username);
            if (user == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");

            String token = jwtService.generateToken(username, user.getRole());
            verificationCodes.remove(username); // remove used code

            Map<String, String> response = new HashMap<>();
            response.put("token", token);

            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid verification code");
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam String username) {
        Staff user = staffService.findByUsername(username);
        if (user != null) {
            String email=user.getEmail();
            String token = UUID.randomUUID().toString();
            user.setResetToken(token);
            user.setResetTokenExpiry(LocalDateTime.now().plusMinutes(20));
            staffService.saveUser(user);
            String text="Password rest here is the token: " +token;
            String subject = "Password Reset Token";
            emailService.sendingEmails(email,subject,text);
            return ResponseEntity.ok("Reset token sent");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestParam String token, @RequestParam String newPassword) {
        Staff user = staffService.findByResetToken(token);
        if (user != null && user.getResetTokenExpiry().isAfter(LocalDateTime.now())) {
            staffService.changePassword(token,newPassword);
            return ResponseEntity.ok("Password reset successful");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid or expired token");
    }
    @GetMapping("/allStaff")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?>allUsers(){
        List<Staff> allStaffList=staffService.allUsers();
        if(allStaffList!=null){
            return new ResponseEntity<>(allStaffList, HttpStatus.OK);
        }
        return new ResponseEntity<>("no staff found",HttpStatus.NOT_FOUND);
    }
    @GetMapping("/findStaff/{userName}")
    @PreAuthorize("hasAuthority('Admin')")
    public ResponseEntity<?> findStaffByUserName(@PathVariable("userName") String userName){
        Staff staff=staffService.findByUsername(userName);
        if(staff!=null){
            return new ResponseEntity<>(staff, HttpStatus.OK);
        }
        return new ResponseEntity<>("no staff found",HttpStatus.NOT_FOUND);

    }
    @GetMapping("/findStaffById/{id}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> findStaffById(@PathVariable("id") int id){
        Staff staff=staffService.findUser(id);
        if(staff!=null){
            return new ResponseEntity<>(staff, HttpStatus.OK);
        }
        return new ResponseEntity<>("no staff found",HttpStatus.NOT_FOUND);

    }
    @PostMapping("/changePassword/{userId}")
    @PreAuthorize("hasAuthority('Admin')")
    public ResponseEntity<String> changePassword(
            @PathVariable String userId,
            @RequestParam String oldPassword,
            @RequestParam String newPassword) {

        try {
            staffService.changePassword(userId, oldPassword, newPassword);
            return ResponseEntity.ok("Password changed successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("An error occurred");
        }
    }
    @DeleteMapping("/deleteStaff/{id}")
    @PreAuthorize("hasAuthority('Admin')")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        try {
            staffService.deleteUser(id);
            return ResponseEntity.ok("Staff member deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("An error occurred");
        }
    }
    @PutMapping("/updateStaff/{id}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<Staff> updateUser(
            @PathVariable int id,
            @RequestBody Staff updatedStaff) {
        try {
            Staff updated = staffService.updateUser(id, updatedStaff);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
}