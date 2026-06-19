package com.managestudent.JDBC.controller;

import com.managestudent.JDBC.entity.ResponseBean;
import com.managestudent.JDBC.entity.Student;
import com.managestudent.JDBC.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/students")
    public ResponseEntity<ResponseBean> addStudent(@RequestBody Student student){
        ResponseBean response = service.createStudent(student);
        try{
            return new ResponseEntity<ResponseBean>(response,HttpStatus.OK);
        }catch (Exception e) {
            System.out.println(e);
            return new ResponseEntity<ResponseBean>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("students/{id}")
    public ResponseEntity<ResponseBean> findById(@PathVariable int id){
        ResponseBean response = null;
        try{
            response = service.findById(id);
            return new ResponseEntity<ResponseBean>(response,HttpStatus.OK);
        } catch(Exception e) {
             return new ResponseEntity<ResponseBean>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/allStudents")
    public ResponseEntity<ResponseBean> allStudent(){
        ResponseBean response = null;
        try{
            response = service.getAllStudents();
            return new ResponseEntity<ResponseBean>(response,HttpStatus.OK);
        } catch(Exception e) {
             return new ResponseEntity<ResponseBean>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<ResponseBean> deleteById(@PathVariable int id){
        ResponseBean response = null;
        try{
            response = service.deleteStudent(id);
            return new ResponseEntity<ResponseBean>(response,HttpStatus.OK);
        } catch(Exception e) {
             return new ResponseEntity<ResponseBean>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<ResponseBean> UpdateById(@PathVariable int id , @RequestBody Student student){
        ResponseBean response = null;
        try{
            response = service.updateStudent(id, student);
            return new ResponseEntity<ResponseBean>(response,HttpStatus.OK);
        } catch(Exception e) {
             return new ResponseEntity<ResponseBean>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/students/search")
    public ResponseEntity<ResponseBean> findByName(@RequestBody Student student){
        ResponseBean response = null;
        try{
            response = service.getStudentByName(student);
            return new ResponseEntity<ResponseBean>(response,HttpStatus.OK);
        } catch(Exception e) {
             return new ResponseEntity<ResponseBean>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/students/bulk")
    public ResponseEntity<ResponseBean> bulkUpload(@RequestParam("file") MultipartFile file){
        ResponseBean response = null;
        try{
            response = service.bulkUpload(file);
            return new ResponseEntity<ResponseBean>(response,HttpStatus.OK);
        } catch(Exception e) {
             return new ResponseEntity<ResponseBean>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
