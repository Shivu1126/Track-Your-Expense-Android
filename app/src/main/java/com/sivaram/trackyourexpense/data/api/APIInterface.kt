package com.sivaram.trackyourexpense.data.api

import com.sivaram.trackyourexpense.data.remote.dto.Category
import com.sivaram.trackyourexpense.data.remote.dto.Summary
import com.sivaram.trackyourexpense.data.remote.dto.Transaction
import com.sivaram.trackyourexpense.data.remote.dto.User
import com.sivaram.trackyourexpense.data.remote.dto.response.AuthResponse
import com.sivaram.trackyourexpense.data.remote.dto.response.ExpenseResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface APIInterface {
    @FormUrlEncoded
    @POST("login")
    suspend fun login(
        @Field("email") email: String,
        @Field("password") password: String
    ): AuthResponse

    @FormUrlEncoded
    @POST("register")
    suspend fun register(
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): AuthResponse

    @FormUrlEncoded
    @POST("add-category")
    suspend fun addCategory(
        @Field("categoryName") category: String,
        @Field("userId") userId: Int
    ): ExpenseResponse

    @GET("get-category")
    suspend fun getCategories(
        @Query("userId") userId: Int
    ): List<Category>

    @FormUrlEncoded
    @POST("add-expense")
    suspend fun addExpense(
        @Field("userId") userId: Int,
        @Field("categoryId") categoryId: Int,
        @Field("amount") amount: String,
        @Field("expenseDate") date: String,
        @Field("description") description: String
    ): ExpenseResponse

    @GET("get-expense")
    suspend fun getExpense(
        @Query("userId") userId: Int,
        @Query("month") month: Int,
        @Query("year") year: Int
    ): List<Transaction>

    @FormUrlEncoded
    @POST("update-expense")
    suspend fun updateExpense(
        @Field("id") id: Int,
        @Field("userId") userId: Int,
        @Field("categoryId") categoryId: Int,
        @Field("amount") amount: String,
        @Field("expenseDate") date: String,
        @Field("description") description: String
    ): ExpenseResponse

    @FormUrlEncoded
    @POST("delete-expense")
    suspend fun deleteExpense(
        @Field("id") expenseId: Int,
        @Field("userId") userId: Int
    ): ExpenseResponse

    @GET("get-user")
    suspend fun getUser(
        @Query("userId") userId: Int
    ): User

    @GET("get-summary")
    suspend fun getSummary(
        @Query("userId") userId: Int,
    ): List<Summary>

}