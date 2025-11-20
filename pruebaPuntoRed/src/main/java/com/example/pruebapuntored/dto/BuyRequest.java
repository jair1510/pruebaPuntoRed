package com.example.pruebapuntored.dto;

public class BuyRequest {
    private String supplierId;
    private int value;
    private String cellPhone;

    public BuyRequest() {}

    public BuyRequest(String supplierId, int value, String cellPhone) {
        this.supplierId = supplierId;
        this.value = value;
        this.cellPhone = cellPhone;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {  // <- corregido
        this.value = value;
    }

    public String getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(String cellPhone) {
        this.cellPhone = cellPhone;
    }
}
