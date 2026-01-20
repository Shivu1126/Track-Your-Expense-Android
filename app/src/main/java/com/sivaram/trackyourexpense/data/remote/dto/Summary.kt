package com.sivaram.trackyourexpense.data.remote.dto

import java.math.BigDecimal

data class Summary (
    val year: Int,
    val month: Int,
    val totalExpense: BigDecimal,
    val totalIncome: BigDecimal,
    val totalBalance: BigDecimal
)