package org.example.productapi.dto.response

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import org.example.productapi.entity.Product
import java.time.LocalDateTime

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class ProductResponse(
    val productNo: Long,
    val productName: String,
    val productThumbnail: String,
    val productPrice: Int,
    val productSalePrice: Int?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
) {
    constructor(product: Product) : this(
        productNo = product.id,
        productName = product.productName,
        productThumbnail = product.productThumbnail,
        productPrice = product.productPrice,
        productSalePrice = product.productSalePrice,
        createdAt = product.createdAt,
        updatedAt = product.updatedAt,
    )
}
