package com.sivaram.trackyourexpense.ui.mainscreens

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository

class MainScreenViewModelFactory(
    private val databaseRepository: DatabaseRepository,
    context: Context
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainScreenViewModel::class.java)) {
            return MainScreenViewModel(databaseRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}