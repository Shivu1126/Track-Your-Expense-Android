package com.sivaram.trackyourexpense.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sivaram.trackyourexpense.data.local.SessionManager
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository
import com.sivaram.trackyourexpense.data.remote.state.LoginState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val databaseRepository: DatabaseRepository,
    private val sessionManager: SessionManager
) : ViewModel() {
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    fun onLoginSuccess(userId: Int) {
        sessionManager.saveLogin(userId)
    }
    fun login(email: String, password: String){
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            _loginState.value = databaseRepository.login(email, password)
        }
    }

    fun resetLoginState(){
        _loginState.value = LoginState.Idle
    }
}