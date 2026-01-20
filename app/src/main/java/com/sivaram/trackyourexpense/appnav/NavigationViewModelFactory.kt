package com.sivaram.trackyourexpense.appnav

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sivaram.trackyourexpense.data.local.SessionManager

class NavigationViewModelFactory(
    context: Context
): ViewModelProvider.Factory{
    private val sessionManager =
        SessionManager(context.applicationContext)

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NavigationViewModel::class.java)) {
            return NavigationViewModel(sessionManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}