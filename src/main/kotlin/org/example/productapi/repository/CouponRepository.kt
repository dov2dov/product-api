package org.example.productapi.repository

import org.example.productapi.entity.Coupon
import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDateTime

interface CouponRepository : JpaRepository<Coupon, Long> {

    fun findByIdAndCouponBeginDateBeforeAndCouponExpiredDateAfterAndIsUse(
        id: Long,
        couponBeginDate: LocalDateTime? = LocalDateTime.now(),
        couponExpiredDate: LocalDateTime? = LocalDateTime.now(),
        isUse: Boolean? = true
    ): Coupon?
}