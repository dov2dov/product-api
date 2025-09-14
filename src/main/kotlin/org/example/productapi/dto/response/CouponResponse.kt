package org.example.productapi.dto.response

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import jakarta.persistence.Column
import org.example.productapi.dto.response.ProductResponse
import org.example.productapi.entity.Coupon
import org.example.productapi.entity.Product
import java.time.LocalDateTime

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class CouponResponse(
    val couponNo: Long,
    val couponName: String,
    val couponType: Int,
    val couponBeginDate: LocalDateTime? = null,
    val couponExpiredDate: LocalDateTime? = null,
    val couponDiscountRate: Int? = null,
    val couponDiscountPrice: Int? = null,
    val couponMaxDiscountPrice: Int? = null,
) {
    constructor(coupon: Coupon) : this(
        couponNo = coupon.id,
        couponName = coupon.couponName,
        couponType = coupon.couponType,
        couponBeginDate = coupon.couponBeginDate,
        couponExpiredDate = coupon.couponExpiredDate,
        couponDiscountRate = coupon.couponDiscountRate,
        couponDiscountPrice = coupon.couponDiscountPrice,
        couponMaxDiscountPrice = coupon.couponMaxDiscountPrice,
    )
}