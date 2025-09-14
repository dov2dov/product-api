package org.example.productapi.dto.request

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import jakarta.validation.constraints.Pattern

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class ProductRequest(
    @field:Pattern(
        regexp = "^(createdAt|updatedAt|price|salePrice)$",
        message = "createdAt, updatedAt, price, salePrice 값 중 하나만 사용이 가능합니다."
    )
    val order: String? = "createdAt",
    
    @field:Pattern(
        regexp = "^(ASC|DESC)$",
        message = "ASC, DESC 값 중 하나만 사용이 가능합니다."
    )
    val orderType: String? = "DESC",
)
