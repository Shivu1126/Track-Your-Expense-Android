package com.sivaram.trackyourexpense.ui.home

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository
import com.sivaram.trackyourexpense.data.remote.state.GetExpenseState
import com.sivaram.trackyourexpense.data.remote.state.MonthYearState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import java.net.SocketTimeoutException

@RequiresApi(Build.VERSION_CODES.O)
class HomeViewModel(
    private val databaseRepository: DatabaseRepository
): ViewModel() {
    private val _getExpenseState = MutableStateFlow<GetExpenseState>(GetExpenseState.Idle)
    val getExpenseState: StateFlow<GetExpenseState> = _getExpenseState

    private val _monthYearState = MutableStateFlow(MonthYearState())
    val monthYearState: StateFlow<MonthYearState> = _monthYearState

    fun updateMonthYear(year: Int, month: Int) {
        _monthYearState.value = MonthYearState(year, month)
    }

    fun loadExpenses(userId: Int, month: Int, year: Int) {
        viewModelScope.launch {
            try{
                Log.d("HomeViewModel", "loadExpenses: $userId $month $year")
                _getExpenseState.value = GetExpenseState.Loading
                _getExpenseState.value = databaseRepository.getExpenses(userId, month, year)
            }catch (e: SocketTimeoutException) {
                _getExpenseState.value = GetExpenseState.Error("Server is slow, try again")
            } catch (e: IOException) {
                _getExpenseState.value =
                    GetExpenseState.Error("Please check your internet connection")
            } catch (e: Exception) {
                _getExpenseState.value = GetExpenseState.Error("Unknown Error")
            }
        }
    }
}