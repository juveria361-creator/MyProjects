package com.managestudent.JDBC.service;

import com.managestudent.JDBC.entity.ResponseBean;
import com.managestudent.JDBC.entity.Student;
import com.managestudent.JDBC.entity.Errors;
import com.managestudent.JDBC.repositry.StudentRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepositary repositary;

    public ResponseBean createStudent(Student student) {
        ResponseBean responseBean = new ResponseBean();
        List<Errors> validation = validateStudent(student);

        if (!validation.isEmpty()) {
            responseBean.setSuccess(false);
            responseBean.setMessage("Validation failed");
            responseBean.setErrors(validation);
            responseBean.setData(null);
            responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
            return responseBean;
        }

        Student savedStudent = repositary.save(student);

        responseBean.setSuccess(true);
        responseBean.setMessage("Student created successfully");
        responseBean.setData(savedStudent);
        responseBean.setErrors(null);
        responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
    
        return responseBean;
    }
    

    public ResponseBean findById(int id){

        ResponseBean responseBean = new ResponseBean();
        try {
            Student studentDetails = repositary.find(id);
            if(null != studentDetails ) {
                responseBean.setSuccess(true);
                responseBean.setMessage("Student Found");
                responseBean.setData(studentDetails);
                responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
            } else {
                responseBean.setSuccess(false);
                responseBean.setMessage("Student With id "+id+" not Found");
                responseBean.setError_code("STUDENT_NOT_FOUND");
                responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
            }
            
        } catch (Exception e ) {
                responseBean.setSuccess(false);
                responseBean.setMessage(e.getMessage());
                responseBean.setError_code("STUDENT_NOT_FOUND");        

        }
        return  responseBean;
    }

    public ResponseBean getAllStudents(){
        ResponseBean responseBean = new ResponseBean();
        List<Student> s = repositary.getAllStudent();
        if (!s.isEmpty()) {
            responseBean.setSuccess(true);
            responseBean.setMessage("Got all Students");
            responseBean.setData(s);
            responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
        }else{
            responseBean.setSuccess(false);
            responseBean.setMessage("Student not found");
            responseBean.setError_code("STUDENTS_NOT_FOUND");
        }

        return responseBean;
    }

    public ResponseBean deleteStudent(int id){
        ResponseBean responseBean = new ResponseBean();
        int delete = repositary.deleteStudent(id);
        if(delete > 0){
            responseBean.setSuccess(true);
            responseBean.setMessage("Deleted sucessfull");
            responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
        }else{
            responseBean.setSuccess(false);
            responseBean.setMessage("Student not found");
            responseBean.setError_code("NOT_FOUND");
            responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
        }
        return responseBean;
    }

    public ResponseBean updateStudent(int id, Student student){
        ResponseBean responseBean = new ResponseBean();
        student.setId(id);
        List<Errors> validation = validateStudent(student);
        if(!validation.isEmpty()){
            responseBean.setSuccess(false);
            responseBean.setMessage("Validation failed");
            responseBean.setErrors(validation);
            responseBean.setData(null);
            responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
            return responseBean;
        }

        repositary.updateStudent(id, student);
        responseBean.setSuccess(true);
        responseBean.setMessage("Student Updated Sucessfully");
        responseBean.setData(student);
        responseBean.setErrors(null);
        responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));
    
        return responseBean;
    }

    public ResponseBean getStudentByName(Student student){
        ResponseBean responseBean = new ResponseBean();

        List<Student> studentsDetailList = repositary.getByStudentName(student);

        responseBean.setSuccess(true);
        responseBean.setTimestamp(new Timestamp(System.currentTimeMillis()));

        if (!studentsDetailList.isEmpty()) {
            responseBean.setMessage("Student Found");
            responseBean.setData(studentsDetailList);
        } else {
            responseBean.setMessage("No students found");
            responseBean.setData(new ArrayList<>());
        }

        return responseBean;
    }

    public ResponseBean bulkUpload(MultipartFile file) {
        ResponseBean responseBean = new ResponseBean();
        int created = 0;
        int failed = 0;
        List<Errors> allerrors = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()));

            String line;
            boolean firstLine = true;
            int index = 1;
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                index++;
                try {

                    String[] data = line.split(",");
                    Student student = new Student();

                    student.setFirst_name(data[0]);
                    student.setLast_name(data[1]);
                    student.setEmailId(data[2]);
                    String bDate = data[3].trim();

                    if (!bDate.isEmpty()) {
                        try {
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                            LocalDate localDate = LocalDate.parse(bDate, formatter);
                            student.setBDate(java.sql.Date.valueOf(localDate));
                        } catch (Exception e) {
                            Errors errors = new Errors();
                            errors.setIndex(index);
                            errors.setField("bDate");
                            errors.setErrormessage("Invalid bDate format. Use dd-MM-yyyy");
                            allerrors.add(errors);
                            continue; // skip this row
                        }
                    }
                    String phone = data[4].trim();
                    if (!phone.isEmpty() && phone.matches("^\\d{10}$")) {
                        phone = "+91-" + phone;
                    }
                    student.setPhoneNo(phone);
                    student.setAddress(data[5]);
                    String gpa = data[6].trim();
                    if(!gpa.isEmpty()) {
                        student.setGpa(Float.parseFloat(data[6]));
                    }
                    student.setStatus(data[7]);

                    List<Errors> validate = validateStudent(student);
                    if (validate.isEmpty()) {
                        repositary.save(student);
                        created++;
                    } else {
                        failed++;

                        for (Errors errors : validate) {
                            errors.setIndex(index);
                            allerrors.add(errors);
                        }
                    }
                } catch (Exception e) {
                    failed++;

                    Errors error = new Errors();
                    error.setIndex(index);
                    error.setErrormessage("Invalid row data: " + e.getMessage());

                    allerrors.add(error);
                }
            }
            responseBean.setCreated(created);
            responseBean.setFailed(failed);
            responseBean.setErrors(allerrors);

            if (failed > 0) {
                responseBean.setSuccess(false);
                responseBean.setMessage("Bulk creation completed with errors");
            } else {
                responseBean.setSuccess(true);
                responseBean.setMessage("Bulk creation completed successfully");
            }
            return responseBean;

        } catch (Exception e) {
            throw new RuntimeException("CSV upload failed: " + e.getMessage());
        }
    }

    public List<Errors> validateStudent(Student student){

        List<Errors> listerror = new ArrayList<Errors>();
        // student.setFirst_name(student.getFirst_name() == null ? null : student.getFirst_name().trim());
        // student.setLast_name(student.getLast_name() == null ? null : student.getLast_name().trim());
        // student.setEmailId(student.getEmailId() == null ? null : student.getEmailId().trim().toLowerCase());
        // student.setPhoneNo(student.getPhoneNo() == null ? "" : student.getPhoneNo().trim());
        // student.setAddress(student.getAddress() == null ? "" : student.getAddress().trim());
        // student.setStatus(student.getStatus() == null ? null : student.getStatus().trim().toLowerCase());

        
        if (student.getFirst_name() == null || student.getFirst_name().trim().isEmpty()) {
            Errors errors = new Errors();
            errors.setField("First_name");
            errors.setErrormessage("First name is required");
            listerror.add(errors);
        }

        else if (!student.getFirst_name().matches("^[A-Za-z]+$")) {
            Errors errors = new Errors();
            errors.setField("First_name");
            errors.setErrormessage("First name cannot contain Special charactor or number ");
            listerror.add(errors);
        }

        else if (student.getFirst_name().length() < 2 || student.getFirst_name().length() > 50) {
            Errors errors = new Errors();
            errors.setField("First_name");
            errors.setErrormessage("more then 1 charactor is required");
            listerror.add(errors);
        }

        if (student.getLast_name() == null || student.getLast_name().trim().isEmpty()) {
            Errors errors = new Errors();
            errors.setField("Last_name");
            errors.setErrormessage("Last Name Required");
            listerror.add(errors);
        }

        else if (!student.getLast_name().matches("^[A-Za-z ]+$")) {
            Errors errors = new Errors();
            errors.setField("Last_name");
            errors.setErrormessage("First name cannot contain Special charactor or number");
            listerror.add(errors);
        }

        else if (student.getLast_name().length() < 2 || student.getLast_name().length() > 50) {
            Errors errors = new Errors();
            errors.setField("Last_name");
            errors.setErrormessage("Last name must be more the 1 charactor");
            listerror.add(errors);
        }

        if (student.getEmailId() == null || student.getEmailId().trim().isEmpty()) {
            Errors errors = new Errors();
            errors.setField("Email_id");
            errors.setErrormessage("Email required");
            listerror.add(errors);
        }
        else if(!student.getEmailId().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")){
            Errors errors = new Errors();
            errors.setField("Email_id");
            errors.setErrormessage("Invalid Email");
            listerror.add(errors);
        }
        else {
            Student existingStudent = repositary.findByEmail(student.getEmailId());

            if (existingStudent != null && existingStudent.getId() != student.getId()) {
                Errors errors = new Errors();
                errors.setField("Email Id");
                errors.setErrormessage("Email already exists");
                listerror.add(errors);
            }
        }

        if (student.getBDate() != null) {
            int age = java.time.Period.between(
                    student.getBDate().toLocalDate(),
                    java.time.LocalDate.now()).getYears();

            if (age < 10 || age > 30) {
                Errors errors = new Errors();
                errors.setField("Age");
                errors.setErrormessage("Age must be between 10 to 30");
                listerror.add(errors);
            }
        }

        if (!student.getPhoneNo().isEmpty() &&
                !student.getPhoneNo().matches("^\\+91-\\d{10}$")) {
            Errors errors = new Errors();
            errors.setField("Phone number");
            errors.setErrormessage("Invalid Phone Number");
            listerror.add(errors);
        }

        if (student.getAddress().length() > 255) {
            Errors errors = new Errors();
            errors.setField("PhoneNo");
            errors.setErrormessage("Address must be 255 charactor");
            listerror.add(errors);
        }

        if (student.getGpa() < 0 || student.getGpa() >10) {
            Errors errors = new Errors();
            errors.setField("Gpa");
            errors.setErrormessage("GPA must be between 1 to 10");
            listerror.add(errors);
        }

        if (student.getStatus() == null || !(student.getStatus().equals("active")
                || student.getStatus().equals("inactive") || student.getStatus().equals("graduated"))) {
            Errors errors = new Errors();
            errors.setField("Status");
            errors.setErrormessage("Ivaled Status");
            listerror.add(errors);
        }
        
        return listerror;
    }

}
