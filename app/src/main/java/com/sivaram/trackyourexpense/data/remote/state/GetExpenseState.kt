package com.sivaram.trackyourexpense.data.remote.state

import com.sivaram.trackyourexpense.data.remote.dto.Transaction
import java.math.BigDecimal

sealed class GetExpenseState {
    object Idle : GetExpenseState()
    object Loading : GetExpenseState()
    data class Success(
        val transactions: List<Transaction>,
        val totalBalanceAmount: BigDecimal,
        val expenseAmount: BigDecimal,
        val incomeAmount: BigDecimal
    ) : GetExpenseState()
    data class Error(val message: String): GetExpenseState()
}