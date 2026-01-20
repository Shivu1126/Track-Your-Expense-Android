package com.sivaram.trackyourexpense.ui.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository

class HomeViewModelFactory(
    private val databaseRepository: DatabaseRepository,
    context: Context
) : ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(databaseRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}