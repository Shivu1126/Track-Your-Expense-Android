package com.sivaram.trackyourexpense.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sivaram.trackyourexpense.data.local.SessionManager
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository
import com.sivaram.trackyourexpense.data.remote.state.RegisterState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val databaseRepository: DatabaseRepository,
    private val sessionManager: SessionManager
) : ViewModel() {
    private val _registerState = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val registerState: StateFlow<RegisterState> = _registerState

    private val _snackBar = MutableSharedFlow<String>()
    val snackBar = _snackBar.asSharedFlow()

    fun register(name: String, email: String, password: String){
        viewModelScope.launch {
            _registerState.value = RegisterState.Loading
            _registerState.value = databaseRepository.register(name, email, password)
        }
    }

    fun onRegisterSuccess(userId: Int) {
        sessionManager.saveLogin(userId)
    }

    fun resetRegisterState(){
        _registerState.value = RegisterState.Idle
    }
    private fun showSnackBar(message: String) {
        viewModelScope.launch {
            _snackBar.emit(message)
        }
    }
}