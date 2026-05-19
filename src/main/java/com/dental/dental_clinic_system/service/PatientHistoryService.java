package com.dental.dental_clinic_system.service;

import com.dental.dental_clinic_system.domain.HistoryDetail;
import com.dental.dental_clinic_system.domain.PatientHistory;
import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.repository.PatientHistoryRepo;
import com.dental.dental_clinic_system.repository.PatientInfoRepo;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class PatientHistoryService {
    private final PatientHistoryRepo patientHistoryRepo;
    private final PatientInfoRepo patientInfoRepo;
        @Value("${patientBackUp.path}")
    private String uploadPath;
    @Autowired
    public PatientHistoryService(PatientHistoryRepo patientHistoryRepo, PatientInfoRepo patientInfoRepo) {
        this.patientHistoryRepo = patientHistoryRepo;
        this.patientInfoRepo = patientInfoRepo;
    }

    public void saveHistory(PatientHistory patientHistory){
        if(patientHistory!=null){
            patientHistoryRepo.save(patientHistory);
            saveToExcel(patientHistory);
        }
    }
    public List<PatientHistory>allHistories(){
        return patientHistoryRepo.findAll();
    }
    public PatientHistory findByHistoryId(int id){
        return patientHistoryRepo.findById(id).orElse(null);
    }
    public PatientHistory findHistoryByPatientInfo(int id){
        PatientInfo patient=patientInfoRepo.findById(id).orElse(null);
        if(patient!=null){
            return  patientHistoryRepo.findByPatientInfo(patient).orElse(null);
        }
        return null;
    }
    public PatientHistory updatePatientHistory(int historyId, PatientHistory updatedPatientHistory) {
        return patientHistoryRepo.findById(historyId)
                .map(existingPatientHistory -> {
                    existingPatientHistory.setAnyMedicalTreatment(updatedPatientHistory.getAnyMedicalTreatment());
                    existingPatientHistory.setPenicillinAllergic(updatedPatientHistory.getPenicillinAllergic());
                    existingPatientHistory.setProblemWithDentalAnesthesia(updatedPatientHistory.getProblemWithDentalAnesthesia());
                    existingPatientHistory.setProblemWithCertainTypeDentalTreatment(updatedPatientHistory.getProblemWithCertainTypeDentalTreatment());
                    existingPatientHistory.setSevereDentalExtraction(updatedPatientHistory.getSevereDentalExtraction());
                    existingPatientHistory.setOralSurgery(updatedPatientHistory.getOralSurgery());
                    existingPatientHistory.setAlignmentOrOrthodentalProcedure(updatedPatientHistory.getAlignmentOrOrthodentalProcedure());
                    existingPatientHistory.setPregnant(updatedPatientHistory.getPregnant());
                    existingPatientHistory.setSmoking(updatedPatientHistory.getSmoking());
                    existingPatientHistory.setAlcoholDrinking(updatedPatientHistory.getAlcoholDrinking());

                    // Saving the updated entity
                    return patientHistoryRepo.save(existingPatientHistory);
                })
                .orElseThrow(() -> new RuntimeException("PatientHistory not found with id " + historyId));
    }
    private void saveToExcel(PatientHistory patientHistory){
        Workbook workbook=null;
        try {
            FileInputStream file=new FileInputStream(uploadPath);
            workbook=new XSSFWorkbook(file);
            Sheet sheet= workbook.getSheet("PatientHistory");
            if(sheet==null){
                sheet= workbook.createSheet("PatientHistory");
                createColumnTitles(sheet);
            }
            int rowCount= sheet.getLastRowNum();
            Row row= sheet.createRow(++rowCount);
            fillRowData(row,patientHistory);
            FileOutputStream outputStream=new FileOutputStream(uploadPath);
            workbook.write(outputStream);
            workbook.close();
        }
        catch (IOException ex){
            ex.printStackTrace();

        }
        finally {
            if(workbook!=null){
                try{
                    workbook.close();

                }
                catch (IOException ex){
                    ex.printStackTrace();
                }

            }
        }
    }
    private void fillRowData(Row row, PatientHistory patientHistory) {
        row.createCell(0).setCellValue(patientHistory.getHistoryId()); // History ID
        row.createCell(1).setCellValue(patientHistory.getPatientInfo().getPatientId()); // Patient ID
        row.createCell(2).setCellValue(patientHistory.getPatientInfo().getSurName() + " " + patientHistory.getPatientInfo().getLastName()); // Patient Name
        row.createCell(3).setCellValue(formatHistoryDetail(patientHistory.getAnyMedicalTreatment())); // Any Medical Treatment
        row.createCell(4).setCellValue(formatHistoryDetail(patientHistory.getPenicillinAllergic())); // Penicillin Allergic
        row.createCell(5).setCellValue(formatHistoryDetail(patientHistory.getProblemWithDentalAnesthesia())); // Problem with Dental Anesthesia
        row.createCell(6).setCellValue(formatHistoryDetail(patientHistory.getProblemWithCertainTypeDentalTreatment())); // Problem with Certain Type of Dental Treatment
        row.createCell(7).setCellValue(formatHistoryDetail(patientHistory.getSevereDentalExtraction())); // Severe Dental Extraction
        row.createCell(8).setCellValue(formatHistoryDetail(patientHistory.getOralSurgery())); // Oral Surgery
        row.createCell(9).setCellValue(formatHistoryDetail(patientHistory.getAlignmentOrOrthodentalProcedure())); // Alignment or Orthodental Procedure
        row.createCell(10).setCellValue(formatHistoryDetail(patientHistory.getPregnant())); // Pregnant
        row.createCell(11).setCellValue(formatHistoryDetail(patientHistory.getSmoking())); // Smoking
        row.createCell(12).setCellValue(formatHistoryDetail(patientHistory.getAlcoholDrinking())); // Alcohol Drinking
    }

    // Helper method to handle different types of objects
    private String formatHistoryDetail(HistoryDetail historyDetail) {
        if (historyDetail == null || "No".equalsIgnoreCase(historyDetail.getValue())) {
            // If the HistoryDetail is null or the value explicitly states "No"
            return "No";
        } else if ("Yes".equalsIgnoreCase(historyDetail.getValue())) {
            // If the value is "Yes," append the explanation (if available)
            return historyDetail.getExplanation() != null ? "Yes - " + historyDetail.getExplanation() : "Yes";
        }
        // Handle unexpected values gracefully
        return "Unknown";
    }

    private void createColumnTitles(Sheet sheet) {
        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("#");
        row.createCell(1).setCellValue("patient Id");
        row.createCell(2).setCellValue("Name");
        row.createCell(3).setCellValue("Any Medical Treatment");
        row.createCell(4).setCellValue("Penicillin Allergic");
        row.createCell(5).setCellValue("Problem With Dental Anesthesia");
        row.createCell(6).setCellValue("Problem With Certain Type Dental Treatment");
        row.createCell(7).setCellValue("Severe Dental Extraction");
        row.createCell(8).setCellValue("Oral Surgery");
        row.createCell(9).setCellValue("Alignment Or Orthodental Procedure");
        row.createCell(10).setCellValue("Pregnant");
        row.createCell(11).setCellValue("Smoking");
        row.createCell(12).setCellValue("Alcohol Drinking");


    }
    private void updateExcelRow(PatientHistory patientHistory) {
        Workbook workbook = null;

        try {
            FileInputStream file = new FileInputStream(uploadPath);
            workbook = new XSSFWorkbook(file);

            Sheet sheet = workbook.getSheet("PatientHistory");
            if (sheet != null) {
                for (Row row : sheet) {
                    Cell cell = row.getCell(0);
                    if (cell != null && cell.getCellType() == CellType.NUMERIC && cell.getNumericCellValue() == patientHistory.getHistoryId()) {
                        fillRowData(row, patientHistory);
                        break;
                    }
                }

                FileOutputStream outputStream = new FileOutputStream(uploadPath);
                workbook.write(outputStream);
                workbook.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (workbook != null) {
                try {
                    workbook.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }



}
