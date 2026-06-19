package com.managestudent.JDBC.entity;

import java.sql.Timestamp;
import java.util.List;

public class ResponseBean {

    private boolean success;
    private String message;
    private Timestamp timestamp;
    private List<Errors> errors ;
    private Object data;
    private String error_code;
    private int created;
    private int failed;

    public int getCreated() {
        return created;
    }
    public void setCreated(int created) {
        this.created = created;
    }
    public int getFailed() {
        return failed;
    }
    public void setFailed(int failed) {
        this.failed = failed;
    }
    public boolean getSuccess(){
        return success;
    }
    public void setSuccess(boolean success){
        this.success = success;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public Timestamp getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }
    public List<Errors> getErrors() {
        return errors;
    }
    public void setErrors(List<Errors> errors) {
        this.errors = errors;
    }
    public Object getData() {
        return data;
    }
    public void setData(Object data) {
        this.data = data;
    }
    public String getError_code() {
        return error_code;
    }
    public void setError_code(String error_code) {
        this.error_code = error_code;
    }


    
}
