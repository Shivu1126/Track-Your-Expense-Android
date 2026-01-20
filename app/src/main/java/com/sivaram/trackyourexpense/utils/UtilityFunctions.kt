package com.sivaram.trackyourexpense.utils

import android.os.Build
import android.util.Patterns
import androidx.annotation.RequiresApi
import java.math.BigDecimal
import java.time.Month
import java.time.format.TextStyle
import java.util.Locale

object UtilityFunctions {
    fun isValidEmail(email: String): Boolean{
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    fun isStrongPassword(password: String): Boolean{
        if (password.firstOrNull { it.isDigit() } == null) return false

        if (password.firstOrNull { it.isUpperCase() } == null) return false

        if (password.firstOrNull { it.isLowerCase() } == null) return false

        if (password.firstOrNull { !it.isLetterOrDigit() } == null) return false

        return true
    }
    fun isValidAmount(amount: String): Boolean {
        return try {
            val value = BigDecimal(amount)
            value > BigDecimal.ZERO &&
                    value <= BigDecimal("99999999.99")
        } catch (e: Exception) {
            false
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun monthName(month: Int): String {
        return Month.of(month)
            .getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
    }

}