package com.sivaram.trackyourexpense.data.remote.state

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Error(val message: String) : LoginState()
    data class Success(val userId: Int, val message: String) : LoginState()
}