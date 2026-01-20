package com.sivaram.trackyourexpense.ui.summary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepository
import com.sivaram.trackyourexpense.data.remote.state.GetSummaryState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import java.net.SocketTimeoutException

class SummaryViewModel(
    private val databaseRepository: DatabaseRepository
) : ViewModel() {
    private val _getSummaryState = MutableStateFlow<GetSummaryState>(GetSummaryState.Idle)
    val getSummaryState: StateFlow<GetSummaryState> = _getSummaryState

    fun loadSummary(userId: Int) {
        viewModelScope.launch {
            try{
                _getSummaryState.value = GetSummaryState.Loading
                _getSummaryState.value = databaseRepository.getSummary(userId)
            }catch (e: SocketTimeoutException) {
                _getSummaryState.value = GetSummaryState.Error("Server is slow, try again")
            } catch (e: IOException) {
                _getSummaryState.value =
                    GetSummaryState.Error("Please check your internet connection")
            } catch (e: Exception) {
                e.printStackTrace()
                _getSummaryState.value = GetSummaryState.Error("Unknown Error")
            }
        }
    }
}