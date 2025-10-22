package com.example.couponApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CouponService {

    @Autowired
    private CouponRepository couponRepository;


    public void redeemCoupon(String couponCode, String userId) {
     // your code here

    }
}