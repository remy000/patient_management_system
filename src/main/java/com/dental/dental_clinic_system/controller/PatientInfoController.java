package com.dental.dental_clinic_system.controller;

import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientInfoController {
    private final PatientService patientService;

    @Autowired
    public PatientInfoController(PatientService patientService) {
        this.patientService = patientService;
    }
    @PostMapping(value = "/savePatient")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?>savePatient(@RequestBody PatientInfo patientInfo){
        if(patientInfo!=null){
            PatientInfo patient=patientService.findPatientById(patientInfo.getPatientId());
            if(patient==null) {
                patientService.savePatient(patientInfo);
                return new ResponseEntity<>("Patient saved successfully", HttpStatus.OK);
            }
            else{
                return new ResponseEntity<>("Patient already exists",HttpStatus.BAD_REQUEST);
            }
        }
        return new ResponseEntity<>("Patient Not Saved try again",HttpStatus.BAD_REQUEST);

    }
    @GetMapping(value = "/allPatients")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?>allPatients(){
        List<PatientInfo>allPatients=patientService.allPatient();
        if(allPatients!=null){
            return new ResponseEntity<>(allPatients,HttpStatus.OK);
        }
        return new ResponseEntity<>("No patients found",HttpStatus.BAD_REQUEST);
    }
    @GetMapping("findPatient/{id}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?>findPatientById(@PathVariable("id") int id){
        PatientInfo patient=patientService.findPatientById(id);
        if(patient!=null){
            return new ResponseEntity<>(patient,HttpStatus.OK);
        }
        return new ResponseEntity<>("Patient not found",HttpStatus.BAD_REQUEST);

    }
    @GetMapping("findPatientByName/{surName}/{lastName}/{age}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> findPatientByDetails(@PathVariable("surName") String surName,
                                                  @PathVariable("lastName") String lastName,
                                                  @PathVariable("age") int age) {
        PatientInfo patient=patientService.findPatientBySurName(surName,lastName,age);
        if(patient!=null){
            return new ResponseEntity<>(patient,HttpStatus.OK);
        }
        return new ResponseEntity<>("Patient not found",HttpStatus.BAD_REQUEST);

    }
    @PutMapping(value = "/updatePatient")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?>updatePatient(@RequestBody PatientInfo patientInfo){
        if(patientInfo!=null){

            patientService.updatePatientInfo(patientInfo);
            return new ResponseEntity<>(patientInfo, HttpStatus.OK);
        }
        return new ResponseEntity<>("Patient Not updated try again",HttpStatus.BAD_REQUEST);

    }





}
