package com.Harsh.Bill.Generate.Dto;

import com.Harsh.Bill.Generate.Model.Bill;

public class ThreshHoldDTO {
    private Bill bill;
    private String message;

    public ThreshHoldDTO(Bill bill, String message) {
        this.bill = bill;
        this.message = message;
    }

    public Bill getBill() {
        return bill;
    }

    public void setBill(Bill bill) {
        this.bill = bill;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
