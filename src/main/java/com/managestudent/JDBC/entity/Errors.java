package com.managestudent.JDBC.entity;

public class Errors {
    private int index;
    private String field;
    private String errormessage;

     public Errors(int index, String field, String errormessage) {
        this.field = field;
        this.errormessage = errormessage;
    }
    
    public Errors() {
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getField() {
        return field;
    }
    public void setField(String field) {
        this.field = field;
    }
    public String getErrormessage() {
        return errormessage;
    }
    public void setErrormessage(String errormessage) {
        this.errormessage = errormessage;
    }
}
