package org.example.productapi.service

import org.example.productapi.entity.Coupon
import org.example.productapi.repository.CouponRepository
import org.springframework.stereotype.Service

@Service
class CouponService(
    private val couponRepository: CouponRepository
) {

    fun getCoupon(couponNo: Long): Coupon {
        return couponRepository.findById(couponNo).orElseThrow()
    }
}