package com.sivaram.trackyourexpense.data.remote.state

import com.sivaram.trackyourexpense.data.remote.dto.Summary
import java.math.BigDecimal

sealed class GetSummaryState {
    object Idle: GetSummaryState()
    object Loading: GetSummaryState()
    data class Success(
        val summary: List<Summary>,
        val totalBalanceAmount: BigDecimal,
        val expenseAmount: BigDecimal,
        val incomeAmount: BigDecimal
    ): GetSummaryState()
    data class Error(val message: String): GetSummaryState()
}