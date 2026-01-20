package com.sivaram.trackyourexpense.ui.detail

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository

class DetailViewModelFactory(
    private val databaseRepository: DatabaseRepository,
    context: Context
) : ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetailViewModel::class.java)) {
            return DetailViewModel(databaseRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}