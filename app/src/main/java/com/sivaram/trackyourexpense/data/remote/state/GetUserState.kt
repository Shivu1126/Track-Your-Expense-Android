package com.sivaram.trackyourexpense.data.remote.state

import com.sivaram.trackyourexpense.data.remote.dto.User

sealed class GetUserState {
    object Loading : GetUserState()
    data class Error(val message: String) : GetUserState()
    data class Success(val user: User) : GetUserState()
}