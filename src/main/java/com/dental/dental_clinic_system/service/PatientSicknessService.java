package com.dental.dental_clinic_system.service;

import com.dental.dental_clinic_system.domain.*;
import com.dental.dental_clinic_system.repository.PatientInfoRepo;
import com.dental.dental_clinic_system.repository.PatientSicknessRepo;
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
public class PatientSicknessService {
    private final PatientSicknessRepo patientSicknessRepo;
    private final PatientInfoRepo patientInfoRepo;
        @Value("${patientBackUp.path}")
    private String uploadPath;
    @Autowired
    public PatientSicknessService(PatientSicknessRepo patientSicknessRepo, PatientInfoRepo patientInfoRepo) {
        this.patientSicknessRepo = patientSicknessRepo;
        this.patientInfoRepo = patientInfoRepo;
    }
    public void savePatientSickness(PatientSickness sickness){
        if(sickness!=null){
            patientSicknessRepo.save(sickness);
            saveToExcel(sickness);
        }
    }
    public List<PatientSickness>allRecords(){
        return patientSicknessRepo.findAll();
    }
    public PatientSickness getSicknessById(int id){
        return patientSicknessRepo.findById(id).orElse(null);
    }
    public PatientSickness getPatientSickness(int id){
        PatientInfo patient=patientInfoRepo.findById(id).orElse(null);
        if(patient!=null){
            return  patientSicknessRepo.findByPatient(patient).orElse(null);
        }
        return null;

    }
    public PatientSickness updatePatientSickness(int id, PatientSickness updatedPatientSickness) {
        return patientSicknessRepo.findById(id)
                .map(existingSickness -> {
                    existingSickness.setHeartTrouble(updatedPatientSickness.getHeartTrouble());
                    existingSickness.setHighBloodPressure(updatedPatientSickness.getHighBloodPressure());
                    existingSickness.setDiabetes(updatedPatientSickness.getDiabetes());
                    existingSickness.setLiverDisease(updatedPatientSickness.getLiverDisease());
                    existingSickness.setKidneyDisease(updatedPatientSickness.getKidneyDisease());
                    existingSickness.setVenerealDisease(updatedPatientSickness.getVenerealDisease());
                    existingSickness.setHepatitis(updatedPatientSickness.getHepatitis());
                    existingSickness.setAnaemia(updatedPatientSickness.getAnaemia());
                    existingSickness.setUlcers(updatedPatientSickness.getUlcers());
                    existingSickness.setConvulsionsEpilepsy(updatedPatientSickness.getConvulsionsEpilepsy());
                    existingSickness.setTuberculosis(updatedPatientSickness.getTuberculosis());
                    existingSickness.setGlaucom(updatedPatientSickness.getGlaucom());
                    existingSickness.setAsthma(updatedPatientSickness.getAsthma());
                    existingSickness.setAthritis(updatedPatientSickness.getAthritis());
                    existingSickness.setNoseBleeding(updatedPatientSickness.getNoseBleeding());
                    existingSickness.setSinusitis(updatedPatientSickness.getSinusitis());
                    existingSickness.setChemotherapy(updatedPatientSickness.getChemotherapy());
                    existingSickness.setRadiotherapy(updatedPatientSickness.getRadiotherapy());
                    existingSickness.setTumour(updatedPatientSickness.getTumour());
                    existingSickness.setAids(updatedPatientSickness.getAids());
                    updateExcelRow(updatedPatientSickness);

                    return patientSicknessRepo.save(existingSickness);
                })
                .orElseThrow(() -> new RuntimeException("PatientHistory not found with id " + id));

    }


    private void saveToExcel(PatientSickness patientSickness){
        Workbook workbook=null;
        try {
            FileInputStream file=new FileInputStream(uploadPath);
            workbook=new XSSFWorkbook(file);
            Sheet sheet= workbook.getSheet("PatientSickness");
            if(sheet==null){
                sheet= workbook.createSheet("PatientSickness");
                createColumnTitles(sheet);
            }
            int rowCount= sheet.getLastRowNum();
            Row row= sheet.createRow(++rowCount);
            fillRowData(row,patientSickness);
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
    private void fillRowData(Row row, PatientSickness patientSickness) {
        row.createCell(0).setCellValue(patientSickness.getId()); // Sickness ID
        row.createCell(1).setCellValue(patientSickness.getPatient().getPatientId()); // Patient ID
        row.createCell(2).setCellValue(patientSickness.getPatient().getSurName() + " " + patientSickness.getPatient().getLastName()); // Patient Name
        row.createCell(3).setCellValue(formatSicknessDetail(patientSickness.getHeartTrouble())); // Heart Trouble
        row.createCell(4).setCellValue(formatSicknessDetail(patientSickness.getHighBloodPressure())); // High Blood Pressure
        row.createCell(5).setCellValue(formatSicknessDetail(patientSickness.getDiabetes())); // Diabetes
        row.createCell(6).setCellValue(formatSicknessDetail(patientSickness.getLiverDisease())); // Liver Disease
        row.createCell(7).setCellValue(formatSicknessDetail(patientSickness.getKidneyDisease())); // Kidney Disease
        row.createCell(8).setCellValue(formatSicknessDetail(patientSickness.getVenerealDisease())); // Venereal Disease
        row.createCell(9).setCellValue(formatSicknessDetail(patientSickness.getHepatitis())); // Hepatitis
        row.createCell(10).setCellValue(formatSicknessDetail(patientSickness.getAnaemia())); // Anaemia
        row.createCell(11).setCellValue(formatSicknessDetail(patientSickness.getUlcers())); // Ulcers
        row.createCell(12).setCellValue(formatSicknessDetail(patientSickness.getConvulsionsEpilepsy())); // Convulsions/Epilepsy
        row.createCell(13).setCellValue(formatSicknessDetail(patientSickness.getTuberculosis())); // Tuberculosis
        row.createCell(14).setCellValue(formatSicknessDetail(patientSickness.getGlaucom())); // Glaucoma
        row.createCell(15).setCellValue(formatSicknessDetail(patientSickness.getAsthma())); // Asthma
        row.createCell(16).setCellValue(formatSicknessDetail(patientSickness.getAthritis())); // Arthritis
        row.createCell(17).setCellValue(formatSicknessDetail(patientSickness.getNoseBleeding())); // Nose Bleeding
        row.createCell(18).setCellValue(formatSicknessDetail(patientSickness.getSinusitis())); // Sinusitis
        row.createCell(19).setCellValue(formatSicknessDetail(patientSickness.getChemotherapy())); // Chemotherapy
        row.createCell(20).setCellValue(formatSicknessDetail(patientSickness.getRadiotherapy())); // Radiotherapy
        row.createCell(21).setCellValue(formatSicknessDetail(patientSickness.getTumour())); // Tumor
        row.createCell(22).setCellValue(formatSicknessDetail(patientSickness.getAids())); // AIDS
    }

    // Helper method to format the sickness detail
    private String formatSicknessDetail(SicknessDetail sicknessDetail) {
        if (sicknessDetail == null || "No".equalsIgnoreCase(sicknessDetail.getValue())) {
            // If sicknessDetail is null or explicitly marked as "No"
            return "No";
        } else if ("Yes".equalsIgnoreCase(sicknessDetail.getValue())) {
            // If the value is "Yes," include the explanation if available
            return sicknessDetail.getExplanation() != null ? "Yes - " + sicknessDetail.getExplanation() : "Yes";
        }
        // Handle unexpected or invalid values gracefully
        return "Unknown";
    }


    private void createColumnTitles(Sheet sheet) {
        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("#");
        row.createCell(1).setCellValue("patient Id");
        row.createCell(2).setCellValue("Names");
        row.createCell(3).setCellValue("Heart Trouble");
        row.createCell(4).setCellValue("High Blood pressure");
        row.createCell(5).setCellValue("Diabetes");
        row.createCell(6).setCellValue("Liver Disease");
        row.createCell(7).setCellValue("Kidney Disease");
        row.createCell(8).setCellValue("Venereal Disease");
        row.createCell(9).setCellValue("Hepatitis");
        row.createCell(10).setCellValue("Anaemia");
        row.createCell(11).setCellValue("Ulcers");
        row.createCell(12).setCellValue("Convulsion Epilepsy");
        row.createCell(13).setCellValue("Tuberculosis");
        row.createCell(14).setCellValue("Glaucom");
        row.createCell(15).setCellValue("Asthma");
        row.createCell(16).setCellValue("Arthritis");
        row.createCell(17).setCellValue("Nose Bleeding");
        row.createCell(18).setCellValue("Sinusitis");
        row.createCell(19).setCellValue("Chemotherapy");
        row.createCell(20).setCellValue("Radiotherapy");
        row.createCell(21).setCellValue("Tumour");
        row.createCell(22).setCellValue("AIDS");
    }
    private void updateExcelRow(PatientSickness patientSickness) {
        Workbook workbook = null;

        try {
            FileInputStream file = new FileInputStream(uploadPath);
            workbook = new XSSFWorkbook(file);

            Sheet sheet = workbook.getSheet("PatientSickness");
            if (sheet != null) {
                for (Row row : sheet) {
                    Cell cell = row.getCell(0);
                    if (cell != null && cell.getCellType() == CellType.NUMERIC && cell.getNumericCellValue() == patientSickness.getId()) {
                        fillRowData(row, patientSickness);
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
