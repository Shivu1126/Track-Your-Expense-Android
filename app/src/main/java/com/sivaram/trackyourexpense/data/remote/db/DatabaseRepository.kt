package com.sivaram.trackyourexpense.data.remote.db

import com.sivaram.trackyourexpense.data.remote.dto.Category
import com.sivaram.trackyourexpense.data.remote.state.AddCategoryState
import com.sivaram.trackyourexpense.data.remote.state.AddExpenseState
import com.sivaram.trackyourexpense.data.remote.state.DeleteExpenseState
import com.sivaram.trackyourexpense.data.remote.state.GetExpenseState
import com.sivaram.trackyourexpense.data.remote.state.GetSummaryState
import com.sivaram.trackyourexpense.data.remote.state.GetUserState
import com.sivaram.trackyourexpense.data.remote.state.LoginState
import com.sivaram.trackyourexpense.data.remote.state.RegisterState
import com.sivaram.trackyourexpense.data.remote.state.UpdateExpenseState

interface DatabaseRepository {
    suspend fun login(email: String, password: String): LoginState
    suspend fun register(name: String, email: String, password: String): RegisterState
    suspend fun addCategory(category: String, userId: Int): AddCategoryState
    suspend fun getCategories(userId: Int): List<Category>
    suspend fun addExpense(userId: Int, categoryId: Int, amount: String, expenseDate: String, description: String): AddExpenseState
    suspend fun getExpenses(userId: Int, month: Int, year: Int): GetExpenseState
    suspend fun updateExpense(expenseId: Int, userId: Int, categoryId: Int, amount: String, expenseDate: String, description: String): UpdateExpenseState
    suspend fun deleteExpense(recId: Int, userId: Int): DeleteExpenseState
    suspend fun getUser(userId: Int): GetUserState
    suspend fun getSummary(userId: Int): GetSummaryState
}