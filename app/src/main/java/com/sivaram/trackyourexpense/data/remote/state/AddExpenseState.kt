package com.sivaram.trackyourexpense.data.remote.state

sealed class AddExpenseState {
    object Idle : AddExpenseState()
    object Loading : AddExpenseState()
    data class Error(val message: String) : AddExpenseState()
    data class Success(val message: String) : AddExpenseState()
}