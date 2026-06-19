package com.managestudent.JDBC.entity;

import java.sql.Timestamp;
import java.sql.Date;

public class Student {
    private int id;
    private String first_name;
    private String last_name;
    private String emailId;
    private Date bDate;
    private String phoneNo;
    private String address;
    private Date enrolment_date;
    private float gpa;
    private String status;
    private Timestamp created_at;
    private Timestamp updated_at;

//    public Student(int id, String first_name, String last_name, String emailId, Date bDate, long phoneNo, String address, Date enrolment_date, int gpa, String status, Timestamp created_at, Timestamp updated_at) {
//        this.id = id;
//        this.first_name = first_name;
//        this.last_name = last_name;
//        this.emailId = emailId;
//        this.bDate = bDate;
//        this.phoneNo = phoneNo;
//        this.address = address;
//        this.enrolment_date = enrolment_date;
//        this.gpa = gpa;
//        this.status = status;
//        this.created_at = created_at;
//        this.updated_at = updated_at;
//    }

//    public Student() {
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public java.sql.Date getBDate() {
        return bDate;
    }

    public void setBDate(Date bDate) {
        this.bDate = bDate;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getEnrolment_date() {
        return enrolment_date;
    }

    public void setEnrolment_date(Date enrolment_date) {
        this.enrolment_date = enrolment_date;
    }

    public float getGpa() {
        return gpa;
    }

    public void setGpa(Float gpa) {
        this.gpa = gpa;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Timestamp created_at) {
        this.created_at = created_at;
    }

    public Timestamp getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Timestamp updated_at) {
        this.updated_at = updated_at;
    }
}
