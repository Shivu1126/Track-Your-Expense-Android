package com.sivaram.trackyourexpense.data.remote.state

sealed class UpdateExpenseState {
    object Idle : UpdateExpenseState()
    object Loading : UpdateExpenseState()
    data class Success(val message: String) : UpdateExpenseState()
    data class Error(val message: String) : UpdateExpenseState()
}
