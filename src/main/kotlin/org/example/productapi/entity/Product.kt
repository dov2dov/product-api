package org.example.productapi.entity

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import java.time.Instant
import java.time.LocalDateTime

@Entity
@Table(name = "product", schema = "commerce")
data class Product(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_no", nullable = false)
    val id: Long = 0,

    @Column(name = "product_name", nullable = false, length = 100)
    val productName: String,

    @Column(name = "product_thumbnail", nullable = false)
    val productThumbnail: String,

    @Column(name = "product_description", nullable = false, columnDefinition = "TEXT")
    val productDescription: String,

    @Column(name = "product_price", nullable = false)
    val productPrice: Int,

    @Column(name = "product_sale_price")
    val productSalePrice: Int? = null,

    @Column(name = "is_exhibition", nullable = false)
    val isExhibition: Boolean,

    @Column(name = "is_sell", nullable = false)
    val isSell: Boolean,

    @Column(name = "is_sale", nullable = false)
    val isSale: Boolean,

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime,

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    val updatedAt: LocalDateTime
)