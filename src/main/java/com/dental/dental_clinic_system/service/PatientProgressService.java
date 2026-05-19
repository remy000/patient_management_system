package com.dental.dental_clinic_system.service;

import com.dental.dental_clinic_system.domain.AdditionalField;
import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.domain.PatientProgress;
import com.dental.dental_clinic_system.repository.PatientInfoRepo;
import com.dental.dental_clinic_system.repository.PatientProgressRepo;
import jakarta.transaction.Transactional;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PatientProgressService {
       @Value("${progressBackup.path}")
    private String uploadPath;
    private final PatientInfoRepo patientInfoRepo;
    private final PatientProgressRepo patientProgressRepo;
    @Autowired
    public PatientProgressService(PatientInfoRepo patientInfoRepo, PatientProgressRepo patientProgressRepo) {
        this.patientInfoRepo = patientInfoRepo;
        this.patientProgressRepo = patientProgressRepo;
    }
    public void saveProgress(PatientProgress progress) {
        if (progress != null) {
            patientProgressRepo.save(progress);
            saveProgressToExcel();
        }
    }
    public List<PatientProgress>allProgress(){
        return patientProgressRepo.findAll();
    }

    public List<PatientProgress> findByPatient(int id){
        PatientInfo patient=patientInfoRepo.findById(id).orElse(null);
        if(patient!=null){
            return  patientProgressRepo.findByPatients(patient);
        }
        return null;
    }

    public void saveProgressToExcel() {
        Workbook workbook = null;
        try {
            File file = new File(uploadPath);
            if (file.exists()) {
                try (FileInputStream fileInputStream = new FileInputStream(file)) {
                    workbook = new XSSFWorkbook(fileInputStream);
                }
            } else {
                workbook = new XSSFWorkbook();
            }

            // Retrieve all patient progress data
            List<PatientProgress> allProgress = patientProgressRepo.findAll();

            // Group progress by patient ID
            Map<Integer, List<PatientProgress>> progressByPatient = allProgress.stream()
                    .collect(Collectors.groupingBy(progress -> progress.getPatients().getPatientId()));

            // Create sheets for each patient
            for (Map.Entry<Integer, List<PatientProgress>> entry : progressByPatient.entrySet()) {
                Integer patientId = entry.getKey();
                List<PatientProgress> patientProgressList = entry.getValue();

                Sheet sheet = workbook.getSheet("Patient " + patientId);
                if (sheet == null) {
                    sheet = workbook.createSheet("Patient " + patientId);
                    createColumnTitles(sheet);
                } else {
                    // Clear existing rows (except headers)
                    int rowCount = sheet.getPhysicalNumberOfRows();
                    for (int i = 1; i < rowCount; i++) {
                        Row row = sheet.getRow(i);
                        if (row != null) {
                            sheet.removeRow(row);
                        }
                    }
                }

                // Write progress data
                int rowCount = 1; // Start after headers
                for (PatientProgress progress : patientProgressList) {
                    Row row = sheet.createRow(rowCount++);
                    fillRowData(row, progress);
                }
            }

            // Save the workbook to the file
            try (FileOutputStream outputStream = new FileOutputStream(uploadPath)) {
                workbook.write(outputStream);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            if (workbook != null) {
                try {
                    workbook.close();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }


    private void createColumnTitles(Sheet sheet) {
        Row headerRow = sheet.createRow(0);

        // Define headers for standard columns
        String[] standardHeaders = {
                "Progress ID", "Patient ID", "Names", "Date", "Dentist", "Payment",
                "Balance", "Cashier", "Receipt", "Total"
        };

        // Define headers for additional fields
        String[] additionalFieldHeaders = {
                "Category", "Service", "Cost", "Currency", "Custom Service", "Number of Tooth"
        };
        // Write standard headers
        int columnIndex = 0;
        for (String header : standardHeaders) {
            Cell cell = headerRow.createCell(columnIndex++);
            cell.setCellValue(header);
        }
        // Write additional field headers (repeat for each additional field attribute)
        for (String additionalHeader : additionalFieldHeaders) {
            Cell cell = headerRow.createCell(columnIndex++);
            cell.setCellValue(additionalHeader);
        }
    }


    private void fillRowData(Row row, PatientProgress progress) {
        // Standard fields (replace with actual mapping)
        row.createCell(0).setCellValue(progress.getProgressId());
        row.createCell(1).setCellValue(progress.getPatients().getPatientId());
        row.createCell(2).setCellValue(progress.getPatients().getSurName() + " " + progress.getPatients().getLastName());
        row.createCell(3).setCellValue(progress.getProgressDate().toString());
        row.createCell(4).setCellValue(progress.getDentist());
        row.createCell(5).setCellValue(progress.getPayment());
        row.createCell(6).setCellValue(progress.getBalance());
        row.createCell(7).setCellValue(progress.getCashier());
        row.createCell(8).setCellValue(progress.getReceipt());
        row.createCell(9).setCellValue(progress.getTotal());

        // Add additional fields (if any)
        int additionalFieldIndex = 10;
        if (progress.getAdditionalFields() != null && !progress.getAdditionalFields().isEmpty()) {
            for (AdditionalField additionalField : progress.getAdditionalFields()) {
                // Each additional field will occupy its own column
                row.createCell(additionalFieldIndex++).setCellValue(additionalField.getCategory());
                row.createCell(additionalFieldIndex++).setCellValue(additionalField.getService());
                row.createCell(additionalFieldIndex++).setCellValue(additionalField.getCost());
                row.createCell(additionalFieldIndex++).setCellValue(additionalField.getCurrency());
                row.createCell(additionalFieldIndex++).setCellValue(additionalField.getCustomService());
                row.createCell(additionalFieldIndex++).setCellValue(additionalField.getNumberOfTooth());
            }
        } else {
            // If there are no additional fields, we can either skip or add placeholders
            // For example:
            for (int i = 0; i < 6; i++) {
                row.createCell(additionalFieldIndex++).setCellValue(""); // Empty cells
            }
        }
    }
    public PatientProgress updateProgress(int progressId, PatientProgress updatedProgress) {
        Optional<PatientProgress> existingProgressOpt = patientProgressRepo.findById(progressId);
        if (existingProgressOpt.isPresent()) {
            PatientProgress existingProgress = existingProgressOpt.get();
            existingProgress.setProgressDate(updatedProgress.getProgressDate());
            existingProgress.setDentist(updatedProgress.getDentist());
            existingProgress.setPayment(updatedProgress.getPayment());
            existingProgress.setBalance(updatedProgress.getBalance());
            existingProgress.setCashier(updatedProgress.getCashier());
            existingProgress.setReceipt(updatedProgress.getReceipt());
            existingProgress.setComment(updatedProgress.getComment());
            existingProgress.setTotal(updatedProgress.getTotal());
            existingProgress.setAdditionalFields(updatedProgress.getAdditionalFields());
            // Save the updated progress
            PatientProgress savedProgress = patientProgressRepo.save(existingProgress);
            // Update the Excel file
            saveProgressToExcel();

            return savedProgress;
        } else {
            throw new RuntimeException("Progress not found with id " + progressId);
        }
    }
    @Transactional
    public void deleteProgress(int progressId) {
        if (patientProgressRepo.existsById(progressId)) {
            patientProgressRepo.deleteById(progressId);
        } else {
            throw new RuntimeException("Progress not found with id " + progressId);
        }
    }
}


















