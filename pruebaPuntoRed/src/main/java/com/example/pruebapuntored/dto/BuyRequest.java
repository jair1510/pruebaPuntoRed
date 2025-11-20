package com.example.pruebapuntored.dto;

public class BuyRequest {
    private String supplierId;
    private int amount;
    private String phone;

    public BuyRequest() {}

    public BuyRequest(String supplierId, int amount, String phone) {
        this.supplierId = supplierId;
        this.amount = amount;
        this.phone = phone;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
