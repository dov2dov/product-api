package org.example.productapi.service

import org.example.productapi.dto.response.ProductResponse
import org.example.productapi.entity.Product
import org.example.productapi.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(
    val productRepository: ProductRepository
) {
    fun getAllProducts(): List<ProductResponse?> {
        val result = productRepository.findAllByOrderByCreatedAtDesc()
            .map { product ->
                product?.let { ProductResponse(it) }
            }

        return result
    }

    fun getProduct(productNo: Long): ProductResponse {
        val product = productRepository.findById(productNo).orElseThrow()
        return ProductResponse(product)
    }
}