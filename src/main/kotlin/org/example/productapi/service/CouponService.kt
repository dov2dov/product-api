package org.example.productapi.service

import org.example.productapi.dto.response.CouponResponse
import org.example.productapi.entity.Coupon
import org.example.productapi.repository.CouponRepository
import org.springframework.stereotype.Service

@Service
class CouponService(
    private val couponRepository: CouponRepository
) {
    fun getAllCoupons(): List<CouponResponse?> {
        return couponRepository.findAll().map { coupon ->
            coupon?.let { CouponResponse(it) }
        }
    }

    fun getCoupon(couponNo: Long): Coupon? {
        return couponRepository.findByIdAndCouponBeginDateBeforeAndCouponExpiredDateAfterAndIsUse(id = couponNo)
    }
}