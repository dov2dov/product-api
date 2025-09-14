package org.example.productapi.service

import org.example.productapi.dto.request.ProductRequest
import org.example.productapi.dto.response.ProductResponse
import org.example.productapi.repository.ProductRepository
import org.springframework.stereotype.Service
import kotlin.math.abs

@Service
class ProductService(
    val productRepository: ProductRepository,
    val couponService: CouponService
) {
    fun getAllProducts(request: ProductRequest): List<ProductResponse?> {
        val result =
            when(Pair(request.order, request.orderType)) {
                Pair("createdAt", "DESC") -> productRepository.findAllByOrderByCreatedAtDesc()
                Pair("createdAt", "ASC") -> productRepository.findAllByOrderByCreatedAtAsc()
                Pair("updatedAt", "DESC") -> productRepository.findAllByOrderByUpdatedAtDesc()
                Pair("updatedAt", "ASC") -> productRepository.findAllByOrderByUpdatedAtAsc()
                Pair("price", "DESC") -> productRepository.findAllByOrderByProductPriceDesc()
                Pair("price", "ASC") -> productRepository.findAllByOrderByProductPriceAsc()
                Pair("salePrice", "DESC") -> productRepository.findAllByOrderByProductSalePriceDesc()
                Pair("salePrice", "ASC") -> productRepository.findAllByOrderByProductSalePriceAsc()
                else -> emptyList()
            }

        return result.map { product ->
            product?.let { ProductResponse(it) }
        }
    }

    fun getProduct(productNo: Long): ProductResponse {
        val product = productRepository.findById(productNo).orElseThrow()
        return ProductResponse(product)
    }

    fun getProductCouponSalePrice(productNo: Long, couponNo: Long): Map<String, Int> {
        val product = productRepository.findById(productNo).orElseThrow()
        val productPrice = product.productSalePrice ?: product.productPrice
        val couponSalePrice = couponService.getCoupon(couponNo)?.let {
            if (it.couponType == 2 && it.couponDiscountPrice != null) {
                return@let it.couponDiscountPrice
            } else if (it.couponType == 1 && it.couponDiscountRate != null) {
                val couponDiscount = productPrice * it.couponDiscountRate / 100
                if (it.couponMaxDiscountPrice != null && couponDiscount > it.couponMaxDiscountPrice) {
                    return@let it.couponMaxDiscountPrice
                } else {
                    return@let couponDiscount
                }
            } else {
                return@let 0
            }
        }
        println(couponSalePrice)
        val discountPrice = productPrice - (couponSalePrice ?: 0)
        if (discountPrice < 0) throw Exception("Invalid Coupon")
        val discountRate = abs((discountPrice - productPrice).toDouble() / productPrice * 100).toInt()

        return mapOf(
            "discount_price" to discountPrice,
            "discount_rate" to discountRate
        )
    }
}