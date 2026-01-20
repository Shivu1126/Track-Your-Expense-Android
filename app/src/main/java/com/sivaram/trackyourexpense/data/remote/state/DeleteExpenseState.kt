package com.sivaram.trackyourexpense.data.remote.state

sealed class DeleteExpenseState {
    object Idle : DeleteExpenseState()
    object Loading : DeleteExpenseState()
    data class Success(val message: String) : DeleteExpenseState()
    data class Error(val message: String) : DeleteExpenseState()
}