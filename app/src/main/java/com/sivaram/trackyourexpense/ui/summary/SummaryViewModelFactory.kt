package com.sivaram.trackyourexpense.ui.summary

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository

class SummaryViewModelFactory(
    private val databaseRepository: DatabaseRepository,
    context: Context
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SummaryViewModel::class.java)) {
            return SummaryViewModel(databaseRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}