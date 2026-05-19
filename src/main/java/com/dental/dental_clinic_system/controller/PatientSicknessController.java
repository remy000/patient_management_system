package com.dental.dental_clinic_system.controller;
import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.domain.PatientSickness;
import com.dental.dental_clinic_system.domain.SicknessDetail;
import com.dental.dental_clinic_system.dto.SicknessDetailDto;
import com.dental.dental_clinic_system.dto.SicknessDto;
import com.dental.dental_clinic_system.service.PatientService;
import com.dental.dental_clinic_system.service.PatientSicknessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/sickness")
public class PatientSicknessController {
    private final PatientSicknessService patientSicknessService;
    private final PatientService patientService;
    @Autowired

    public PatientSicknessController(PatientSicknessService patientSicknessService, PatientService patientService) {
        this.patientSicknessService = patientSicknessService;
        this.patientService = patientService;
    }

    @PostMapping("/saveSickness")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> savePatientSickness(@RequestBody SicknessDto sicknessDto) {
        // Step 1: Find the patient by ID
        PatientInfo patientInfo = patientService.findPatientById(sicknessDto.getPatientId());
        if (patientInfo == null) {
            return ResponseEntity.badRequest().body("Invalid patient ID");
        }

        // Step 2: Create a new PatientSickness object
        PatientSickness patientSickness = new PatientSickness();

        // Step 3: Map SicknessDetailDto to SicknessDetail and set in PatientSickness
        patientSickness.setHeartTrouble(new SicknessDetail(
                sicknessDto.getHeartTrouble().getValue(),
                sicknessDto.getHeartTrouble().getExplanation()
        ));

        patientSickness.setHighBloodPressure(new SicknessDetail(
                sicknessDto.getHighBloodPressure().getValue(),
                sicknessDto.getHighBloodPressure().getExplanation()
        ));

        patientSickness.setDiabetes(new SicknessDetail(
                sicknessDto.getDiabetes().getValue(),
                sicknessDto.getDiabetes().getExplanation()
        ));

        // Map the rest of the sickness details similarly
        patientSickness.setLiverDisease(new SicknessDetail(
                sicknessDto.getLiverDisease().getValue(),
                sicknessDto.getLiverDisease().getExplanation()
        ));
        patientSickness.setKidneyDisease(new SicknessDetail(
                sicknessDto.getKidneyDisease().getValue(),
                sicknessDto.getKidneyDisease().getExplanation()
        ));
        patientSickness.setVenerealDisease(new SicknessDetail(
                sicknessDto.getVenerealDisease().getValue(),
                sicknessDto.getVenerealDisease().getExplanation()
        ));
        patientSickness.setHepatitis(new SicknessDetail(
                sicknessDto.getHepatitis().getValue(),
                sicknessDto.getHepatitis().getExplanation()
        ));
        patientSickness.setAnaemia(new SicknessDetail(
                sicknessDto.getAnaemia().getValue(),
                sicknessDto.getAnaemia().getExplanation()
        ));
        patientSickness.setUlcers(new SicknessDetail(
                sicknessDto.getUlcers().getValue(),
                sicknessDto.getUlcers().getExplanation()
        ));
        patientSickness.setConvulsionsEpilepsy(new SicknessDetail(
                sicknessDto.getConvulsionsEpilepsy().getValue(),
                sicknessDto.getConvulsionsEpilepsy().getExplanation()
        ));
        patientSickness.setTuberculosis(new SicknessDetail(
                sicknessDto.getTuberculosis().getValue(),
                sicknessDto.getTuberculosis().getExplanation()
        ));
        patientSickness.setGlaucom(new SicknessDetail(
                sicknessDto.getGlaucom().getValue(),
                sicknessDto.getGlaucom().getExplanation()
        ));
        patientSickness.setAsthma(new SicknessDetail(
                sicknessDto.getAsthma().getValue(),
                sicknessDto.getAsthma().getExplanation()
        ));
        patientSickness.setAthritis(new SicknessDetail(
                sicknessDto.getAthritis().getValue(),
                sicknessDto.getAthritis().getExplanation()
        ));
        patientSickness.setNoseBleeding(new SicknessDetail(
                sicknessDto.getNoseBleeding().getValue(),
                sicknessDto.getNoseBleeding().getExplanation()
        ));
        patientSickness.setSinusitis(new SicknessDetail(
                sicknessDto.getSinusitis().getValue(),
                sicknessDto.getSinusitis().getExplanation()
        ));
        patientSickness.setChemotherapy(new SicknessDetail(
                sicknessDto.getChemotherapy().getValue(),
                sicknessDto.getChemotherapy().getExplanation()
        ));
        patientSickness.setRadiotherapy(new SicknessDetail(
                sicknessDto.getRadiotherapy().getValue(),
                sicknessDto.getRadiotherapy().getExplanation()
        ));
        patientSickness.setTumour(new SicknessDetail(
                sicknessDto.getTumour().getValue(),
                sicknessDto.getTumour().getExplanation()
        ));
        patientSickness.setAids(new SicknessDetail(
                sicknessDto.getAids().getValue(),
                sicknessDto.getAids().getExplanation()
        ));

        // Step 4: Set the patient reference in the PatientSickness object
        patientSickness.setPatient(patientInfo);

        // Step 5: Save the PatientSickness object
        patientSicknessService.savePatientSickness(patientSickness);

        // Step 6: Return a success response
        return ResponseEntity.ok("Patient sickness details saved successfully.");
    }

    @GetMapping("/allSituations")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> allPatientSituation() {
        List<PatientSickness> allSituations = patientSicknessService.allRecords();

        // Create the list of SicknessDto
        List<SicknessDto> situations = new ArrayList<>();

        for (PatientSickness sickness : allSituations) {
            SicknessDto patient = new SicknessDto();
            patient.setId(sickness.getId());
            patient.setPatientId(sickness.getPatient().getPatientId()); // Set patient ID
            patient.setNames(sickness.getPatient().getSurName() + " " + sickness.getPatient().getLastName());

            // Map SicknessDetail to SicknessDetailDto
            patient.setHeartTrouble(new SicknessDetailDto(
                    sickness.getHeartTrouble().getValue(),
                    sickness.getHeartTrouble().getExplanation()
            ));
            patient.setHighBloodPressure(new SicknessDetailDto(
                    sickness.getHighBloodPressure().getValue(),
                    sickness.getHighBloodPressure().getExplanation()
            ));
            patient.setDiabetes(new SicknessDetailDto(
                    sickness.getDiabetes().getValue(),
                    sickness.getDiabetes().getExplanation()
            ));
            patient.setLiverDisease(new SicknessDetailDto(
                    sickness.getLiverDisease().getValue(),
                    sickness.getLiverDisease().getExplanation()
            ));
            patient.setKidneyDisease(new SicknessDetailDto(
                    sickness.getKidneyDisease().getValue(),
                    sickness.getKidneyDisease().getExplanation()
            ));
            patient.setVenerealDisease(new SicknessDetailDto(
                    sickness.getVenerealDisease().getValue(),
                    sickness.getVenerealDisease().getExplanation()
            ));
            patient.setHepatitis(new SicknessDetailDto(
                    sickness.getHepatitis().getValue(),
                    sickness.getHepatitis().getExplanation()
            ));
            patient.setAnaemia(new SicknessDetailDto(
                    sickness.getAnaemia().getValue(),
                    sickness.getAnaemia().getExplanation()
            ));
            patient.setUlcers(new SicknessDetailDto(
                    sickness.getUlcers().getValue(),
                    sickness.getUlcers().getExplanation()
            ));
            patient.setConvulsionsEpilepsy(new SicknessDetailDto(
                    sickness.getConvulsionsEpilepsy().getValue(),
                    sickness.getConvulsionsEpilepsy().getExplanation()
            ));
            patient.setTuberculosis(new SicknessDetailDto(
                    sickness.getTuberculosis().getValue(),
                    sickness.getTuberculosis().getExplanation()
            ));
            patient.setGlaucom(new SicknessDetailDto(
                    sickness.getGlaucom().getValue(),
                    sickness.getGlaucom().getExplanation()
            ));
            patient.setAsthma(new SicknessDetailDto(
                    sickness.getAsthma().getValue(),
                    sickness.getAsthma().getExplanation()
            ));
            patient.setAthritis(new SicknessDetailDto(
                    sickness.getAthritis().getValue(),
                    sickness.getAthritis().getExplanation()
            ));
            patient.setNoseBleeding(new SicknessDetailDto(
                    sickness.getNoseBleeding().getValue(),
                    sickness.getNoseBleeding().getExplanation()
            ));
            patient.setSinusitis(new SicknessDetailDto(
                    sickness.getSinusitis().getValue(),
                    sickness.getSinusitis().getExplanation()
            ));
            patient.setChemotherapy(new SicknessDetailDto(
                    sickness.getChemotherapy().getValue(),
                    sickness.getChemotherapy().getExplanation()
            ));
            patient.setRadiotherapy(new SicknessDetailDto(
                    sickness.getRadiotherapy().getValue(),
                    sickness.getRadiotherapy().getExplanation()
            ));
            patient.setTumour(new SicknessDetailDto(
                    sickness.getTumour().getValue(),
                    sickness.getTumour().getExplanation()
            ));
            patient.setAids(new SicknessDetailDto(
                    sickness.getAids().getValue(),
                    sickness.getAids().getExplanation()
            ));

            situations.add(patient);
        }

        // Return the situations, even if the list is empty
        return ResponseEntity.ok(situations);
    }

    @GetMapping("/patientSituation/{id}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> findByPatient(@PathVariable("id") int id) {
        PatientSickness sickness = patientSicknessService.getPatientSickness(id);

        if (sickness != null) {
            SicknessDto patient = new SicknessDto();
            patient.setId(sickness.getId());
            patient.setPatientId(sickness.getPatient().getPatientId()); // Set patient ID
            patient.setNames(sickness.getPatient().getSurName() + " " + sickness.getPatient().getLastName());

            // Map SicknessDetail to SicknessDetailDto
            patient.setHeartTrouble(new SicknessDetailDto(
                    sickness.getHeartTrouble().getValue(),
                    sickness.getHeartTrouble().getExplanation()
            ));
            patient.setHighBloodPressure(new SicknessDetailDto(
                    sickness.getHighBloodPressure().getValue(),
                    sickness.getHighBloodPressure().getExplanation()
            ));
            patient.setDiabetes(new SicknessDetailDto(
                    sickness.getDiabetes().getValue(),
                    sickness.getDiabetes().getExplanation()
            ));
            patient.setLiverDisease(new SicknessDetailDto(
                    sickness.getLiverDisease().getValue(),
                    sickness.getLiverDisease().getExplanation()
            ));
            patient.setKidneyDisease(new SicknessDetailDto(
                    sickness.getKidneyDisease().getValue(),
                    sickness.getKidneyDisease().getExplanation()
            ));
            patient.setVenerealDisease(new SicknessDetailDto(
                    sickness.getVenerealDisease().getValue(),
                    sickness.getVenerealDisease().getExplanation()
            ));
            patient.setHepatitis(new SicknessDetailDto(
                    sickness.getHepatitis().getValue(),
                    sickness.getHepatitis().getExplanation()
            ));
            patient.setAnaemia(new SicknessDetailDto(
                    sickness.getAnaemia().getValue(),
                    sickness.getAnaemia().getExplanation()
            ));
            patient.setUlcers(new SicknessDetailDto(
                    sickness.getUlcers().getValue(),
                    sickness.getUlcers().getExplanation()
            ));
            patient.setConvulsionsEpilepsy(new SicknessDetailDto(
                    sickness.getConvulsionsEpilepsy().getValue(),
                    sickness.getConvulsionsEpilepsy().getExplanation()
            ));
            patient.setTuberculosis(new SicknessDetailDto(
                    sickness.getTuberculosis().getValue(),
                    sickness.getTuberculosis().getExplanation()
            ));
            patient.setGlaucom(new SicknessDetailDto(
                    sickness.getGlaucom().getValue(),
                    sickness.getGlaucom().getExplanation()
            ));
            patient.setAsthma(new SicknessDetailDto(
                    sickness.getAsthma().getValue(),
                    sickness.getAsthma().getExplanation()
            ));
            patient.setAthritis(new SicknessDetailDto(
                    sickness.getAthritis().getValue(),
                    sickness.getAthritis().getExplanation()
            ));
            patient.setNoseBleeding(new SicknessDetailDto(
                    sickness.getNoseBleeding().getValue(),
                    sickness.getNoseBleeding().getExplanation()
            ));
            patient.setSinusitis(new SicknessDetailDto(
                    sickness.getSinusitis().getValue(),
                    sickness.getSinusitis().getExplanation()
            ));
            patient.setChemotherapy(new SicknessDetailDto(
                    sickness.getChemotherapy().getValue(),
                    sickness.getChemotherapy().getExplanation()
            ));
            patient.setRadiotherapy(new SicknessDetailDto(
                    sickness.getRadiotherapy().getValue(),
                    sickness.getRadiotherapy().getExplanation()
            ));
            patient.setTumour(new SicknessDetailDto(
                    sickness.getTumour().getValue(),
                    sickness.getTumour().getExplanation()
            ));
            patient.setAids(new SicknessDetailDto(
                    sickness.getAids().getValue(),
                    sickness.getAids().getExplanation()
            ));

            return new ResponseEntity<>(patient, HttpStatus.OK);
        }

        return new ResponseEntity<>("No Data Found", HttpStatus.BAD_REQUEST);
    }


    @PutMapping("/updateSickness/{sicknessId}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<PatientSickness> updatePatientHistory(@PathVariable int sicknessId, @RequestBody PatientSickness updatedPatientSickness) {
        PatientSickness updatedSickness = patientSicknessService.updatePatientSickness(sicknessId,updatedPatientSickness);
        return new ResponseEntity<>(updatedSickness, HttpStatus.OK);
    }














}
