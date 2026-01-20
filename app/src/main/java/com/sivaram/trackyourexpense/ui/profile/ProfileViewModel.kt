package com.sivaram.trackyourexpense.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sivaram.trackyourexpense.data.local.SessionManager
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository
import com.sivaram.trackyourexpense.data.remote.state.GetUserState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val databaseRepository: DatabaseRepository,
    private val sessionManager: SessionManager
) : ViewModel() {
    private val _getUserState = MutableStateFlow<GetUserState>(GetUserState.Loading)
    val getUserState: MutableStateFlow<GetUserState> = _getUserState

    fun loadUser(userId: Int){
        viewModelScope.launch {
            try {
                _getUserState.value = GetUserState.Loading
                _getUserState.value = databaseRepository.getUser(userId)
            }
            catch (e: Exception) {
                _getUserState.value = GetUserState.Error("Unknown Error")
            }
        }
    }

    fun logout(){
        sessionManager.logout()
    }
}