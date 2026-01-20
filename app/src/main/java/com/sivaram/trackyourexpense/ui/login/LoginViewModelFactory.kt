package com.sivaram.trackyourexpense.ui.login

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sivaram.trackyourexpense.data.local.SessionManager
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository

class LoginViewModelFactory(
    private val databaseRepository: DatabaseRepository,
    context: Context
) : ViewModelProvider.Factory {
    private val sessionManager =
        SessionManager(context.applicationContext)

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            return LoginViewModel(databaseRepository, sessionManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}
