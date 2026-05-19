package com.dental.dental_clinic_system.service;

import com.dental.dental_clinic_system.domain.PatientInfo;
import com.dental.dental_clinic_system.repository.PatientInfoRepo;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Service
public class PatientService {
      @Value("${patientBackUp.path}")
    private String uploadPath;
    private  final PatientInfoRepo patientInfoRepo;

    @Autowired
    public PatientService(PatientInfoRepo patientInfoRepo) {
        this.patientInfoRepo = patientInfoRepo;
    }

    public void savePatient(PatientInfo patientInfo){
        if(patientInfo!=null) {
            patientInfo.setRegisterDate(LocalDate.now());
            patientInfoRepo.save(patientInfo);
            saveToExcel(patientInfo);
        }

    }
    private void saveToExcel(PatientInfo patientInfo){
        Workbook workbook=null;
        try {
            FileInputStream file=new FileInputStream(uploadPath);
            workbook=new XSSFWorkbook(file);
            Sheet sheet= workbook.getSheet("PatientInfo");
            if(sheet==null){
                sheet= workbook.createSheet("PatientInfo");
                createColumnTitles(sheet);
            }
            int rowCount= sheet.getLastRowNum();
            Row row= sheet.createRow(++rowCount);
            fillRowData(row,patientInfo);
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

    public List<PatientInfo> allPatient(){
        return patientInfoRepo.findAll();
    }


    public PatientInfo findPatientById(int id){
        return patientInfoRepo.findById(id).orElse(null);
    }

    public PatientInfo findPatientBySurName(String surname,String lastName,int age){
        return patientInfoRepo.findBySurNameAndLastNameAndAge(surname,lastName,age).orElse(null);
    }
    public void updatePatientInfo(PatientInfo updatedPatientInfo) {
        PatientInfo existingPatientInfo = patientInfoRepo.findById(updatedPatientInfo.getPatientId()).orElse(null);
        if (existingPatientInfo != null) {
            existingPatientInfo.setSurName(updatedPatientInfo.getSurName());
            existingPatientInfo.setLastName(updatedPatientInfo.getLastName());
            existingPatientInfo.setAddress(updatedPatientInfo.getAddress());
            existingPatientInfo.setCity(updatedPatientInfo.getCity());
            existingPatientInfo.setPhoneNumber(updatedPatientInfo.getPhoneNumber());
            existingPatientInfo.setBirthDate(updatedPatientInfo.getBirthDate());
            existingPatientInfo.setAge(updatedPatientInfo.getAge());
            existingPatientInfo.setSex(updatedPatientInfo.getSex());
            existingPatientInfo.setInsuranceCover(updatedPatientInfo.getInsuranceCover());
            existingPatientInfo.setInsurance(updatedPatientInfo.getInsurance());
            existingPatientInfo.setEmployedAt(updatedPatientInfo.getEmployedAt());
            existingPatientInfo.setEmployerAddress(updatedPatientInfo.getEmployerAddress());
            existingPatientInfo.setOfficePhone(updatedPatientInfo.getOfficePhone());
            existingPatientInfo.setProfession(updatedPatientInfo.getProfession());
            existingPatientInfo.setMaritalStatus(updatedPatientInfo.getMaritalStatus());
            existingPatientInfo.setNationality(updatedPatientInfo.getNationality());
            existingPatientInfo.setLanguage(updatedPatientInfo.getLanguage());
            patientInfoRepo.save(existingPatientInfo);
            updateExcelRow(existingPatientInfo);
        }
    }

    public boolean deletePatient(int id){
        PatientInfo patientInfo=patientInfoRepo.findById(id).orElse(null);
        if(patientInfo!=null){
            patientInfoRepo.delete(patientInfo);
            return true;
        }
        return false;
    }


    private void fillRowData(Row row,PatientInfo patientInfo){
        row.createCell(0).setCellValue(patientInfo.getPatientId());
        row.createCell(1).setCellValue(patientInfo.getSurName());
        row.createCell(2).setCellValue(patientInfo.getLastName());
        row.createCell(3).setCellValue(patientInfo.getAddress());
        row.createCell(4).setCellValue(patientInfo.getCity());
        row.createCell(5).setCellValue(patientInfo.getPhoneNumber());
        row.createCell(6).setCellValue(patientInfo.getBirthDate().toString());
        row.createCell(7).setCellValue(patientInfo.getAge());
        row.createCell(8).setCellValue(patientInfo.getSex());
        row.createCell(9).setCellValue(patientInfo.getInsuranceCover());
        row.createCell(10).setCellValue(patientInfo.getInsurance());
        row.createCell(11).setCellValue(patientInfo.getEmployedAt());
        row.createCell(12).setCellValue(patientInfo.getEmployerAddress());
        row.createCell(13).setCellValue(patientInfo.getOfficePhone());
        row.createCell(14).setCellValue(patientInfo.getProfession());
        row.createCell(15).setCellValue(patientInfo.getMaritalStatus());
        row.createCell(16).setCellValue(patientInfo.getNationality());
        row.createCell(17).setCellValue(patientInfo.getLanguage());
        row.createCell(18).setCellValue(patientInfo.getRegisterDate().toString());


    }
    private void updateExcelRow(PatientInfo patientInfo) {
        Workbook workbook = null;

        try {
            FileInputStream file = new FileInputStream(uploadPath);
            workbook = new XSSFWorkbook(file);

            Sheet sheet = workbook.getSheet("PatientInfo");
            if (sheet != null) {
                for (Row row : sheet) {
                    Cell cell = row.getCell(0);
                    if (cell != null && cell.getCellType() == CellType.NUMERIC && cell.getNumericCellValue() == patientInfo.getPatientId()) {
                        fillRowData(row, patientInfo);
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

    private void createColumnTitles(Sheet sheet) {
        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("Patient ID");
        row.createCell(1).setCellValue("Surname");
        row.createCell(2).setCellValue("Last Name");
        row.createCell(3).setCellValue("Address");
        row.createCell(4).setCellValue("City");
        row.createCell(5).setCellValue("Phone");
        row.createCell(6).setCellValue("Date of Birth");
        row.createCell(7).setCellValue("Age");
        row.createCell(8).setCellValue("Sex");
        row.createCell(9).setCellValue("Insurance Cover");
        row.createCell(10).setCellValue("Insurance");
        row.createCell(11).setCellValue("employedAt");
        row.createCell(12).setCellValue("employer_Address");
        row.createCell(13).setCellValue("office_Phone");
        row.createCell(14).setCellValue("profession");
        row.createCell(15).setCellValue("marital Status");
        row.createCell(16).setCellValue("Nationality");
        row.createCell(17).setCellValue("Language");
        row.createCell(18).setCellValue("Register Date");

    }
}
