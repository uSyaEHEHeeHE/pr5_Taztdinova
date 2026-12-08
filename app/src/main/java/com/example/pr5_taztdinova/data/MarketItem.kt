package com.example.pr5_taztdinova.data

data class MarketItem(
    val itemId: Int,
    val name: String,
    val brand: String,
    val section: String,
    val costRub: Int,
    val discountPercent: Int,
    val warehouse: String,
    val inStockCount: Int,
    val warrantyMonths: Int,
    val details: String,
    val hotlineNumber: String
)
