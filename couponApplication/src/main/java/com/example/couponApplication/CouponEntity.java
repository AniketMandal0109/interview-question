package com.example.couponApplication;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class CouponEntity {

    @Id
    private String code;

    private int quantity;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}