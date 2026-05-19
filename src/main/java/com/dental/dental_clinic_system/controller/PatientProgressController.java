package com.dental.dental_clinic_system.controller;

import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.domain.PatientProgress;
import com.dental.dental_clinic_system.dto.ProgressDto;
import com.dental.dental_clinic_system.repository.PatientProgressRepo;
import com.dental.dental_clinic_system.service.PatientProgressService;
import com.dental.dental_clinic_system.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/progress")
public class PatientProgressController {
    private final PatientProgressService progressService;
    private final PatientService patientService;
    private final PatientProgressRepo patientProgressRepo;

    @Autowired

    public PatientProgressController(PatientProgressService progressService, PatientService patientService,
                                     PatientProgressRepo patientProgressRepo) {
        this.progressService = progressService;
        this.patientService = patientService;
        this.patientProgressRepo = patientProgressRepo;
    }
    @PostMapping("/SaveProgress")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> saveProgress(@RequestBody List<ProgressDto> progressDtoList) {
        for (ProgressDto progressDto : progressDtoList) {
            PatientInfo patientInfo = patientService.findPatientById(progressDto.getPatientId());
            if (patientInfo == null) {
                return ResponseEntity.badRequest().body("Invalid patient ID: " + progressDto.getPatientId());
            }
            PatientProgress progress = new PatientProgress();
            progress.setProgressDate(LocalDate.now());
//            progress.setDent(progressDto.getDent());
//            progress.setSurface(progressDto.getSurface());
            progress.setDentist(progressDto.getDentist());
            progress.setPayment(progressDto.getPayment());
            progress.setBalance(progressDto.getBalance());
            progress.setCashier(progressDto.getCashier());
            progress.setReceipt(progressDto.getReceipt());
            progress.setComment(progressDto.getComment());
            progress.setTotal(progressDto.getTotal());
            progress.setPatients(patientInfo);

            progress.setAdditionalFields(progressDto.getAdditionalFields());
            progressService.saveProgress(progress);
        }
        return new ResponseEntity<>("Patient progress saved", HttpStatus.OK);
    }
    @GetMapping("/allProgresses")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?>allProgress(){
        List<PatientProgress>progresses=progressService.allProgress();
        if(progresses!=null){
            List<ProgressDto>allProgress=new ArrayList<>();

            for(PatientProgress progress:progresses){
                ProgressDto dto=new ProgressDto();
                dto.setProgressId(progress.getProgressId());
                dto.setPatientId(progress.getPatients().getPatientId());
                dto.setNames(progress.getPatients().getSurName()+" "+progress.getPatients().getLastName());
                dto.setProgressDate(progress.getProgressDate());
//                dto.setDent(progress.getDent());
//                dto.setSurface(progress.getSurface());
                dto.setDentist(progress.getDentist());
                dto.setPayment(progress.getPayment());
                dto.setBalance(progress.getBalance());
                dto.setCashier(progress.getCashier());
                dto.setReceipt(progress.getReceipt());
                dto.setComment(progress.getComment());
                dto.setTotal(progress.getTotal());
                dto.setAdditionalFields(progress.getAdditionalFields());
                allProgress.add(dto);
            }
            return new ResponseEntity<>(allProgress,HttpStatus.OK);
        }else{
            return new ResponseEntity<>("No Progress Found",HttpStatus.OK);
        }

    }
    @GetMapping("/patientProgress/{id}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?>findByPatient(@PathVariable("id")int id){
        List<PatientProgress> progresses=progressService.findByPatient(id);
        if(progresses!=null){
            List<ProgressDto>allProgress=new ArrayList<>();
            for(PatientProgress progress:progresses){
                ProgressDto dto=new ProgressDto();
                dto.setProgressId(progress.getProgressId());
                dto.setPatientId(progress.getPatients().getPatientId());
                dto.setNames(progress.getPatients().getSurName()+" "+progress.getPatients().getLastName());
                dto.setProgressDate(progress.getProgressDate());
//                dto.setDent(progress.getDent());
//                dto.setSurface(progress.getSurface());
                dto.setDentist(progress.getDentist());
                dto.setPayment(progress.getPayment());
                dto.setBalance(progress.getBalance());
                dto.setCashier(progress.getCashier());
                dto.setReceipt(progress.getReceipt());
                dto.setComment(progress.getComment());
                dto.setTotal(progress.getTotal());
                dto.setAdditionalFields(progress.getAdditionalFields());
                allProgress.add(dto);
            }
            return new ResponseEntity<>(allProgress,HttpStatus.OK);
        }else{
            return new ResponseEntity<>("No Progress Found",HttpStatus.OK);
        }


    }
    @PutMapping("/{progressId}")
    public ResponseEntity<PatientProgress> updateProgress(@PathVariable int progressId, @RequestBody PatientProgress updatedProgress) {
        PatientProgress updated = progressService.updateProgress(progressId, updatedProgress);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/delete/{progressId}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<String> deleteProgress(@PathVariable int progressId) {
        progressService.deleteProgress(progressId);
        return new ResponseEntity<>("Progress with ID " + progressId + " deleted successfully.", HttpStatus.OK);
    }





















}
