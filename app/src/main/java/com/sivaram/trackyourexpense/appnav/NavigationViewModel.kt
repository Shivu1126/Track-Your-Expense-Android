package com.sivaram.trackyourexpense.appnav

import androidx.lifecycle.ViewModel
import com.sivaram.trackyourexpense.data.local.SessionManager

class NavigationViewModel(
    private val sessionManager: SessionManager
): ViewModel() {
    fun isLoggedIn(): Boolean{
       return sessionManager.isLoggedIn()
    }
    fun getUserId(): Int{
        return sessionManager.getUserId()
    }
}