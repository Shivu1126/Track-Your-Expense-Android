package com.sivaram.trackyourexpense.ui.mainscreens

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository
import com.sivaram.trackyourexpense.data.remote.state.AddCategoryState
import com.sivaram.trackyourexpense.data.remote.state.AddExpenseState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.sivaram.trackyourexpense.data.remote.state.GetCategoryState
import java.io.IOException
import java.net.SocketTimeoutException

class MainScreenViewModel(
    private val databaseRepository: DatabaseRepository
) : ViewModel() {

    private val _addCategoryState = MutableStateFlow<AddCategoryState>(AddCategoryState.Idle)
    val addCategoryState: StateFlow<AddCategoryState> = _addCategoryState

    private val _categoriesState = MutableStateFlow<GetCategoryState>(GetCategoryState.Idle)
    val categoriesState: StateFlow<GetCategoryState> = _categoriesState

    private val _addExpenseState = MutableStateFlow<AddExpenseState>(AddExpenseState.Idle)
    val addExpenseState: StateFlow<AddExpenseState> = _addExpenseState

    fun addCategory(category: String, userId: Int) {
        viewModelScope.launch {
            try {
                _addCategoryState.value = AddCategoryState.Loading
                _addCategoryState.value = databaseRepository.addCategory(category, userId)
            } catch (e: SocketTimeoutException) {
                _addCategoryState.value = AddCategoryState.Error("Server is slow, try again")
            } catch (e: IOException) {
                _addCategoryState.value =
                    AddCategoryState.Error("Please check your internet connection")
            } catch (e: Exception) {
                _addCategoryState.value = AddCategoryState.Error("Unknown Error")
            }
        }
    }

    fun loadCategories(userId: Int) {
        viewModelScope.launch {
            try {
                _categoriesState.value =
                    GetCategoryState.Success(databaseRepository.getCategories(userId))
            } catch (e: SocketTimeoutException) {
                _categoriesState.value = GetCategoryState.Error("Server is slow, please wait")
            } catch (e: IOException) {
                _categoriesState.value =
                    GetCategoryState.Error("Please check your internet connection")
            } catch (e: Exception) {
                _categoriesState.value = GetCategoryState.Error("Unknown Error")
            }
        }
    }

    fun addExpense(
        userId: Int, categoryId: Int,
        amount: String,
        expenseDate: String,
        description: String
    ) {
        viewModelScope.launch {
            try {
                _addExpenseState.value = AddExpenseState.Loading
                _addExpenseState.value = databaseRepository.addExpense(
                    userId = userId,
                    categoryId = categoryId,
                    amount = amount,
                    expenseDate = expenseDate,
                    description = description
                )
            }catch (e: SocketTimeoutException) {
                _addExpenseState.value = AddExpenseState.Error("Server is slow, try again")
            } catch (e: IOException) {
                Log.d("MainScreenViewModel", "addExpense: ${e.message}")
                _addExpenseState.value = AddExpenseState.Error("Please check your internet connection")
            } catch (e: Exception) {
                _addExpenseState.value = AddExpenseState.Error("Unknown Error")
            }
        }
    }

    fun resetAddExpenseState(){
        _addExpenseState.value = AddExpenseState.Idle
    }

    fun resetAddCategoryState() {
        _addCategoryState.value = AddCategoryState.Idle
    }
}