package com.example.couponApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/coupons")
public class CouponController {

    @Autowired
    private CouponService couponService;

    @PostMapping("/redeem")
    public ResponseEntity<String> redeemCoupon(
            @RequestParam(name = "coupon_code", required = false) String couponCode,
            @RequestParam(name = "user_id", required = false) String userId) {
        try {
            couponService.redeemCoupon(couponCode, userId);
            return ResponseEntity.ok("Coupon redeemed successfully by user " + userId);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}