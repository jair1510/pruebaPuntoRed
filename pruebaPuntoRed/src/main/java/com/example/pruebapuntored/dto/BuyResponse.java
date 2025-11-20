package com.example.pruebapuntored.dto;

public class BuyResponse {
    private String transactionalID;
    private String message;
    private String cellPhone;
    private int value;
    private boolean success;

    public BuyResponse() {}

    public String getTransactionalID() {
        return transactionalID;
    }

    public void setTransactionalID(String transactionalID) {
        this.transactionalID = transactionalID;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(String cellPhone) {
        this.cellPhone = cellPhone;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
