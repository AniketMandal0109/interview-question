package com.example.couponApplication;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CouponRepository extends JpaRepository<CouponEntity, String> {

    Optional<CouponEntity> findByCode(String code);

}