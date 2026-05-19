package com.dental.dental_clinic_system.controller;

import com.dental.dental_clinic_system.domain.HistoryDetail;
import com.dental.dental_clinic_system.domain.PatientHistory;
import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.dto.HistoryDetailDto;
import com.dental.dental_clinic_system.dto.HistoryDto;
import com.dental.dental_clinic_system.service.PatientHistoryService;
import com.dental.dental_clinic_system.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/history")
public class PatientHistoryController {
    private final PatientHistoryService patientHistoryService;
    private final PatientService patientService;
    @Autowired

    public PatientHistoryController(PatientHistoryService patientHistoryService, PatientService patientService) {
        this.patientHistoryService = patientHistoryService;
        this.patientService = patientService;
    }
    @PostMapping("/saveHistory")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> saveHistory(@RequestBody HistoryDto historyDto) {
        // Step 1: Find the patient by ID
        PatientInfo patientInfo = patientService.findPatientById(historyDto.getPatientId());
        if (patientInfo == null) {
            return ResponseEntity.badRequest().body("Invalid patient ID");
        }

        // Step 2: Create a new PatientHistory object
        PatientHistory patientHistory = new PatientHistory();

        // Step 3: Map HistoryDto fields to HistoryDetail and set them in PatientHistory
        patientHistory.setAnyMedicalTreatment(new HistoryDetail(
                historyDto.getAnyMedicalTreatment().getValue(),
                historyDto.getAnyMedicalTreatment().getExplanation()
        ));
        patientHistory.setPenicillinAllergic(new HistoryDetail(
                historyDto.getPenicillinAllergic().getValue(),
                historyDto.getPenicillinAllergic().getExplanation()
        ));
        patientHistory.setProblemWithDentalAnesthesia(new HistoryDetail(
                historyDto.getProblemWithDentalAnesthesia().getValue(),
                historyDto.getProblemWithDentalAnesthesia().getExplanation()
        ));
        patientHistory.setProblemWithCertainTypeDentalTreatment(new HistoryDetail(
                historyDto.getProblemWithCertainTypeDentalTreatment().getValue(),
                historyDto.getProblemWithCertainTypeDentalTreatment().getExplanation()
        ));
        patientHistory.setSevereDentalExtraction(new HistoryDetail(
                historyDto.getSevereDentalExtraction().getValue(),
                historyDto.getSevereDentalExtraction().getExplanation()
        ));
        patientHistory.setOralSurgery(new HistoryDetail(
                historyDto.getOralSurgery().getValue(),
                historyDto.getOralSurgery().getExplanation()
        ));
        patientHistory.setAlignmentOrOrthodentalProcedure(new HistoryDetail(
                historyDto.getAlignmentOrOrthodentalProcedure().getValue(),
                historyDto.getAlignmentOrOrthodentalProcedure().getExplanation()
        ));
        patientHistory.setPregnant(new HistoryDetail(
                historyDto.getPregnant().getValue(),
                historyDto.getPregnant().getExplanation()
        ));
        patientHistory.setSmoking(new HistoryDetail(
                historyDto.getSmoking().getValue(),
                historyDto.getSmoking().getExplanation()
        ));
        patientHistory.setAlcoholDrinking(new HistoryDetail(
                historyDto.getAlcoholDrinking().getValue(),
                historyDto.getAlcoholDrinking().getExplanation()
        ));

        // Step 4: Set the PatientInfo reference in PatientHistory
        patientHistory.setPatientInfo(patientInfo);

        // Step 5: Save the patient history
        patientHistoryService.saveHistory(patientHistory);

        // Return success message
        return ResponseEntity.ok("Patient History details saved successfully.");
    }

    @GetMapping("/allHistories")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> getAllHistories() {
        // Fetch all patient histories
        List<PatientHistory> allHistories = patientHistoryService.allHistories();

        // Create the list of HistoryDto
        List<HistoryDto> histories = new ArrayList<>();

        // Map each PatientHistory to HistoryDto
        for (PatientHistory patientHistory : allHistories) {
            HistoryDto history = new HistoryDto();

            // Set ID and patient information
            history.setHistoryId(patientHistory.getHistoryId());
            history.setPatientId(patientHistory.getPatientInfo().getPatientId()); // Set patient ID
            history.setNames(patientHistory.getPatientInfo().getSurName() + " " + patientHistory.getPatientInfo().getLastName()); // Set patient names

            // Map HistoryDetail to HistoryDetailDto
            history.setAnyMedicalTreatment(new HistoryDetailDto(
                    patientHistory.getAnyMedicalTreatment().getValue(),
                    patientHistory.getAnyMedicalTreatment().getExplanation()
            ));
            history.setPenicillinAllergic(new HistoryDetailDto(
                    patientHistory.getPenicillinAllergic().getValue(),
                    patientHistory.getPenicillinAllergic().getExplanation()
            ));
            history.setProblemWithDentalAnesthesia(new HistoryDetailDto(
                    patientHistory.getProblemWithDentalAnesthesia().getValue(),
                    patientHistory.getProblemWithDentalAnesthesia().getExplanation()
            ));
            history.setProblemWithCertainTypeDentalTreatment(new HistoryDetailDto(
                    patientHistory.getProblemWithCertainTypeDentalTreatment().getValue(),
                    patientHistory.getProblemWithCertainTypeDentalTreatment().getExplanation()
            ));
            history.setSevereDentalExtraction(new HistoryDetailDto(
                    patientHistory.getSevereDentalExtraction().getValue(),
                    patientHistory.getSevereDentalExtraction().getExplanation()
            ));
            history.setOralSurgery(new HistoryDetailDto(
                    patientHistory.getOralSurgery().getValue(),
                    patientHistory.getOralSurgery().getExplanation()
            ));
            history.setAlignmentOrOrthodentalProcedure(new HistoryDetailDto(
                    patientHistory.getAlignmentOrOrthodentalProcedure().getValue(),
                    patientHistory.getAlignmentOrOrthodentalProcedure().getExplanation()
            ));
            history.setPregnant(new HistoryDetailDto(
                    patientHistory.getPregnant().getValue(),
                    patientHistory.getPregnant().getExplanation()
            ));
            history.setSmoking(new HistoryDetailDto(
                    patientHistory.getSmoking().getValue(),
                    patientHistory.getSmoking().getExplanation()
            ));
            history.setAlcoholDrinking(new HistoryDetailDto(
                    patientHistory.getAlcoholDrinking().getValue(),
                    patientHistory.getAlcoholDrinking().getExplanation()
            ));

            // Add the mapped HistoryDto to the list
            histories.add(history);
        }

        // Return the histories, even if the list is empty
        return ResponseEntity.ok(histories);
    }


    @GetMapping("/patientHistory/{id}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<?> findByPatient(@PathVariable("id") int id) {
        // Fetch the patient history by patient ID
        PatientHistory patientHistory = patientHistoryService.findHistoryByPatientInfo(id);

        if (patientHistory != null) {
            // Create the HistoryDto object
            HistoryDto dto = new HistoryDto();

            // Set the basic details
            dto.setHistoryId(patientHistory.getHistoryId());
            dto.setPatientId(patientHistory.getPatientInfo().getPatientId());
            dto.setNames(patientHistory.getPatientInfo().getSurName() + " " + patientHistory.getPatientInfo().getLastName());

            // Map each history detail to HistoryDetailDto
            dto.setAnyMedicalTreatment(new HistoryDetailDto(
                    patientHistory.getAnyMedicalTreatment().getValue(),
                    patientHistory.getAnyMedicalTreatment().getExplanation()
            ));
            dto.setPenicillinAllergic(new HistoryDetailDto(
                    patientHistory.getPenicillinAllergic().getValue(),
                    patientHistory.getPenicillinAllergic().getExplanation()
            ));
            dto.setProblemWithDentalAnesthesia(new HistoryDetailDto(
                    patientHistory.getProblemWithDentalAnesthesia().getValue(),
                    patientHistory.getProblemWithDentalAnesthesia().getExplanation()
            ));
            dto.setProblemWithCertainTypeDentalTreatment(new HistoryDetailDto(
                    patientHistory.getProblemWithCertainTypeDentalTreatment().getValue(),
                    patientHistory.getProblemWithCertainTypeDentalTreatment().getExplanation()
            ));
            dto.setSevereDentalExtraction(new HistoryDetailDto(
                    patientHistory.getSevereDentalExtraction().getValue(),
                    patientHistory.getSevereDentalExtraction().getExplanation()
            ));
            dto.setOralSurgery(new HistoryDetailDto(
                    patientHistory.getOralSurgery().getValue(),
                    patientHistory.getOralSurgery().getExplanation()
            ));
            dto.setAlignmentOrOrthodentalProcedure(new HistoryDetailDto(
                    patientHistory.getAlignmentOrOrthodentalProcedure().getValue(),
                    patientHistory.getAlignmentOrOrthodentalProcedure().getExplanation()
            ));
            dto.setPregnant(new HistoryDetailDto(
                    patientHistory.getPregnant().getValue(),
                    patientHistory.getPregnant().getExplanation()
            ));
            dto.setSmoking(new HistoryDetailDto(
                    patientHistory.getSmoking().getValue(),
                    patientHistory.getSmoking().getExplanation()
            ));
            dto.setAlcoholDrinking(new HistoryDetailDto(
                    patientHistory.getAlcoholDrinking().getValue(),
                    patientHistory.getAlcoholDrinking().getExplanation()
            ));

            // Return the DTO
            return new ResponseEntity<>(dto, HttpStatus.OK);
        }

        // Return an error if no history is found
        return new ResponseEntity<>("No History Found", HttpStatus.BAD_REQUEST);
    }


    @PutMapping("/updateHistory/{historyId}")
    @PreAuthorize("hasAnyAuthority('Admin', 'Staff')")
    public ResponseEntity<PatientHistory> updatePatientHistory(@PathVariable int historyId, @RequestBody PatientHistory updatedPatientHistory) {
        PatientHistory updatedHistory = patientHistoryService.updatePatientHistory(historyId, updatedPatientHistory);
        return new ResponseEntity<>(updatedHistory, HttpStatus.OK);
    }

}
