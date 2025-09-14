package org.example.productapi.repository

import org.example.productapi.entity.Product
import org.springframework.data.jpa.repository.JpaRepository

interface ProductRepository : JpaRepository<Product, Long> {

    fun findAllByOrderByCreatedAtAsc(): List<Product?>

    fun findAllByOrderByCreatedAtDesc(): List<Product?>

    fun findAllByOrderByUpdatedAtAsc(): List<Product?>

    fun findAllByOrderByUpdatedAtDesc(): List<Product?>

    fun findByIsSaleAndIsSellAndIsExhibition(isSale: Boolean, isSell: Boolean, isExhibition: Boolean): List<Product?>

    fun findAllByOrderByProductPriceAsc(): List<Product?>

    fun findAllByOrderByProductPriceDesc(): List<Product?>

    fun findAllByOrderByProductSalePriceAsc(): List<Product?>

    fun findAllByOrderByProductSalePriceDesc(): List<Product?>

}