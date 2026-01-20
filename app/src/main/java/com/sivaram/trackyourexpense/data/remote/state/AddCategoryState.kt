package com.sivaram.trackyourexpense.data.remote.state

sealed class AddCategoryState {
    object Idle : AddCategoryState()
    object Loading : AddCategoryState()
    data class Error(val message: String) : AddCategoryState()
    data class Success(val message: String) : AddCategoryState()
}