package org.example.productapi.controller

import org.example.productapi.dto.request.ProductRequest
import org.example.productapi.dto.response.CouponResponse
import org.example.productapi.dto.response.ProductResponse
import org.example.productapi.service.CouponService
import org.example.productapi.service.ProductService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/coupons")
class CouponController(
    private val couponService: CouponService
) {

    @GetMapping("")
    fun getCoupons(
    ): List<CouponResponse?> {
        return couponService.getAllCoupons()
    }
}