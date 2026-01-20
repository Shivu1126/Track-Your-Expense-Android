package com.sivaram.trackyourexpense.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository
import com.sivaram.trackyourexpense.data.remote.state.AddCategoryState
import com.sivaram.trackyourexpense.data.remote.state.DeleteExpenseState
import com.sivaram.trackyourexpense.data.remote.state.GetCategoryState
import com.sivaram.trackyourexpense.data.remote.state.UpdateExpenseState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import java.net.SocketTimeoutException

class DetailViewModel(
    private val databaseRepository: DatabaseRepository
) : ViewModel(){
    private val _addCategoryState = MutableStateFlow<AddCategoryState>(AddCategoryState.Idle)
    val addCategoryState: StateFlow<AddCategoryState> = _addCategoryState

    private val _categoriesState = MutableStateFlow<GetCategoryState>(GetCategoryState.Idle)
    val categoriesState: StateFlow<GetCategoryState> = _categoriesState

    private val _updateExpenseState = MutableStateFlow<UpdateExpenseState>(UpdateExpenseState.Idle)
    val updateExpenseState: StateFlow<UpdateExpenseState> = _updateExpenseState

    private val _deleteExpenseState = MutableStateFlow<DeleteExpenseState>(DeleteExpenseState.Idle)
    val deleteExpenseState: StateFlow<DeleteExpenseState> = _deleteExpenseState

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

    fun updateExpense(
        expenseId: Int, userId: Int, categoryId: Int, amount: String, expenseDate: String, description: String
    ){
        viewModelScope.launch {
            try {
                _updateExpenseState.value = UpdateExpenseState.Loading
                _updateExpenseState.value = databaseRepository.updateExpense(
                    expenseId = expenseId,
                    userId = userId,
                    categoryId = categoryId,
                    amount = amount,
                    expenseDate = expenseDate,
                    description = description
                )
            }
            catch (e: SocketTimeoutException) {
                _updateExpenseState.value = UpdateExpenseState.Error("Server is slow, try again")
            }
            catch (e: IOException) {
                _updateExpenseState.value = UpdateExpenseState.Error("Please check your internet connection")
            }
            catch (e: Exception) {
                _updateExpenseState.value = UpdateExpenseState.Error("Unknown Error")
            }
        }
    }

    fun deleteExpense(recId: Int, userId: Int){
        viewModelScope.launch {
            try {
                _deleteExpenseState.value = DeleteExpenseState.Loading
                _deleteExpenseState.value = databaseRepository.deleteExpense(recId, userId)
            }
            catch (e: Exception){
                _deleteExpenseState.value = DeleteExpenseState.Error("Something went wrong")
            }
        }
    }

    fun resetDeleteExpenseState(){
        _deleteExpenseState.value = DeleteExpenseState.Idle
    }

    fun resetUpdateExpenseState(){
        _updateExpenseState.value = UpdateExpenseState.Idle
    }

    fun resetAddCategoryState() {
        _addCategoryState.value = AddCategoryState.Idle
    }
}