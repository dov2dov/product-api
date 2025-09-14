package org.example.productapi.controller

import org.example.productapi.dto.request.ProductRequest
import org.example.productapi.dto.response.ProductResponse
import org.example.productapi.service.ProductService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/products")
class ProductController(
    private val productService: ProductService
) {

    @GetMapping("")
    fun getProducts(
        request: ProductRequest,
    ): List<ProductResponse?> {
        return productService.getAllProducts(request)
    }

    @GetMapping("/{id}")
    fun getProductDetails(
        @PathVariable id: String
    ): ProductResponse {
        return productService.getProduct(id.toLong())
    }

    @GetMapping("/{id}/couponDiscount")
    fun getProductCouponDiscount(
        @PathVariable id: String,
        @RequestParam couponNo: Long,
    ): Map<String, Int> {
        return productService.getProductCouponSalePrice(id.toLong(), couponNo)
    }

}