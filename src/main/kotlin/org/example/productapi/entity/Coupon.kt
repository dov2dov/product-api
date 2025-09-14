package org.example.productapi.entity

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.hibernate.validator.internal.util.privilegedactions.LoadClass
import java.time.Instant
import java.time.LocalDateTime

@Entity
@Table(name = "coupon", schema = "commerce")
data class Coupon(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "coupon_no", nullable = false)
    val id: Long = 0,

    @Column(name = "coupon_name", nullable = false, length = 100)
    val couponName: String = "",

    @Column(name = "coupon_type")
    val couponType: Int = 0,

    @Column(name = "coupon_begin_date")
    val couponBeginDate: LocalDateTime? = null,

    @Column(name = "coupon_expired_date")
    val couponExpiredDate: LocalDateTime? = null,

    @Column(name = "is_use", nullable = false)
    val isUse: Boolean = false,

    @Column(name = "coupon_discount_rate")
    val couponDiscountRate: Int? = null,

    @Column(name = "coupon_discount_price")
    val couponDiscountPrice: Int? = null,

    @Column(name = "coupon_max_discount_price")
    val couponMaxDiscountPrice: Int? = null,

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now()
)