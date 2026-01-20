package com.sivaram.trackyourexpense.data.remote.db

import android.util.Log
import com.sivaram.trackyourexpense.data.api.APIClient
import com.sivaram.trackyourexpense.data.remote.dto.Category
import com.sivaram.trackyourexpense.data.remote.dto.Summary
import com.sivaram.trackyourexpense.data.remote.dto.Transaction
import com.sivaram.trackyourexpense.data.remote.dto.User
import com.sivaram.trackyourexpense.data.remote.dto.response.AuthResponse
import com.sivaram.trackyourexpense.data.remote.dto.response.ExpenseResponse
import com.sivaram.trackyourexpense.data.remote.state.AddCategoryState
import com.sivaram.trackyourexpense.data.remote.state.AddExpenseState
import com.sivaram.trackyourexpense.data.remote.state.DeleteExpenseState
import com.sivaram.trackyourexpense.data.remote.state.GetExpenseState
import com.sivaram.trackyourexpense.data.remote.state.GetSummaryState
import com.sivaram.trackyourexpense.data.remote.state.GetUserState
import com.sivaram.trackyourexpense.data.remote.state.LoginState
import com.sivaram.trackyourexpense.data.remote.state.RegisterState
import com.sivaram.trackyourexpense.data.remote.state.UpdateExpenseState
import java.math.BigDecimal


class DatabaseRepositoryImpl : DatabaseRepository{
    override suspend fun login(
        email: String,
        password: String
    ): LoginState {
        val resp: AuthResponse = APIClient.api.login(email, password)
        if(resp.isSuccess){
            return LoginState.Success(resp.id, resp.message)
        }
        return LoginState.Error(resp.message)
    }

    override suspend fun register(
        name: String,
        email: String,
        password: String
    ): RegisterState {
        val resp: AuthResponse = APIClient.api.register(name, email, password)
        if(resp.isSuccess){
            return RegisterState.Success(resp.id, resp.message)
        }
        return RegisterState.Error(resp.message)
    }

    override suspend fun addCategory(
        category: String,
        userId: Int
    ): AddCategoryState {
        val resp: ExpenseResponse = APIClient.api.addCategory(category, userId)
        if(resp.isSuccess)
            return AddCategoryState.Success(resp.message)
        return AddCategoryState.Error(resp.message)
    }

    override suspend fun getCategories(userId: Int): List<Category>{
        return APIClient.api.getCategories(userId)
    }

    override suspend fun addExpense(
        userId: Int,
        categoryId: Int,
        amount: String,
        expenseDate: String,
        description: String
    ): AddExpenseState {
        val resp: ExpenseResponse = APIClient.api.addExpense(
            userId = userId,
            categoryId = categoryId,
            amount = amount,
            date = expenseDate,
            description = description
        )
        if(resp.isSuccess)
            return AddExpenseState.Success(resp.message)
        return AddExpenseState.Error(resp.message)
    }

    override suspend fun getExpenses(
        userId: Int,
        month: Int,
        year: Int
    ): GetExpenseState {
        val resp: List<Transaction> = APIClient.api.getExpense(
            userId = userId,
            month = month,
            year = year
        )
        var expenseAmount = BigDecimal.ZERO
        var incomeAmount = BigDecimal.ZERO

        resp.forEach { transaction ->
            if (transaction.amount < BigDecimal.ZERO) {
                expenseAmount = expenseAmount.add(transaction.amount.abs())
            } else {
                incomeAmount = incomeAmount.add(transaction.amount)
            }
        }

        val totalBalanceAmount = incomeAmount.subtract(expenseAmount)
        return GetExpenseState.Success(resp, totalBalanceAmount, expenseAmount, incomeAmount)
    }

    override suspend fun updateExpense(
        expenseId: Int,
        userId: Int,
        categoryId: Int,
        amount: String,
        expenseDate: String,
        description: String
    ): UpdateExpenseState {
        val resp: ExpenseResponse = APIClient.api.updateExpense(
            id = expenseId,
            userId = userId,
            categoryId = categoryId,
            amount = amount,
            date = expenseDate,
            description = description
        )
        if(resp.isSuccess)
            return UpdateExpenseState.Success(resp.message)
        return UpdateExpenseState.Error(resp.message)
    }

    override suspend fun deleteExpense(
        recId: Int,
        userId: Int
    ): DeleteExpenseState {
        val resp: ExpenseResponse = APIClient.api.deleteExpense(
            expenseId = recId,
            userId = userId
        )
        if(resp.isSuccess)
            return DeleteExpenseState.Success(resp.message)
        return DeleteExpenseState.Error(resp.message)
    }

    override suspend fun getUser(userId: Int): GetUserState {
        val resp: User = APIClient.api.getUser(userId)
        if(resp.id==-1)
            return GetUserState.Error("User not found")
        return GetUserState.Success(resp)
    }

    override suspend fun getSummary(userId: Int): GetSummaryState {
        val resp: List<Summary> = APIClient.api.getSummary(userId)
        Log.d("Summary", "$resp")
        var expenseAmount = BigDecimal.ZERO
        var incomeAmount = BigDecimal.ZERO
        var balanceAmount = BigDecimal.ZERO

        resp.forEach { summary ->

            val expense = summary.totalExpense
            val income = summary.totalIncome
            val balance = summary.totalBalance

            expenseAmount = expenseAmount.add(expense)
            incomeAmount = incomeAmount.add(income)
            balanceAmount = balanceAmount.add(balance)
        }
        return GetSummaryState.Success(resp, balanceAmount, expenseAmount, incomeAmount)
    }
}