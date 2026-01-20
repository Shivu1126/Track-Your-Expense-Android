package com.sivaram.trackyourexpense.data.remote.dto

import java.math.BigDecimal

data class Transaction(
    val id: Int,
    val userId: Int,
    val categoryId: Int,
    val categoryName: String,
    val amount: BigDecimal,
    val expenseDate: String,
    val createdAt: String,
    val description: String
)