package com.sivaram.trackyourexpense.data.remote.state

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.YearMonth

@RequiresApi(Build.VERSION_CODES.O)
data class MonthYearState (
    val year: Int  = YearMonth.now().year,
    val month: Int = YearMonth.now().monthValue
)