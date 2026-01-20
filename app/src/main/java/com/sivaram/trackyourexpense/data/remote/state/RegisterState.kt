package com.sivaram.trackyourexpense.data.remote.state

sealed class RegisterState {
    object Idle : RegisterState()
    object Loading : RegisterState()
    data class Success(val userId: Int, val message: String) : RegisterState()
    data class Error(val message: String) : RegisterState()
}