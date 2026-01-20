package com.sivaram.trackyourexpense.data.remote.dto

import java.math.BigDecimal

data class GroupedTransactions(
    val date: String,
    val dayName: String,
    val transactions: List<Transaction>,
    val totalAmount: BigDecimal
)