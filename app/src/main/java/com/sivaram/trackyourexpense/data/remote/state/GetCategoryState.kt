package com.sivaram.trackyourexpense.data.remote.state

import com.sivaram.trackyourexpense.data.remote.dto.Category

sealed class GetCategoryState{
    object Idle: GetCategoryState()
    object Loading: GetCategoryState()
    data class Error(val message: String): GetCategoryState()
    data class Success(val categories: List<Category>): GetCategoryState()
}