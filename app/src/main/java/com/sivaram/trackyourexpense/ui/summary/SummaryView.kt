package com.sivaram.trackyourexpense.ui.summary

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepositoryImpl
import com.sivaram.trackyourexpense.data.remote.dto.Summary
import com.sivaram.trackyourexpense.data.remote.state.GetSummaryState
import com.sivaram.trackyourexpense.ui.theme.TrackYourExpenseTheme
import com.sivaram.trackyourexpense.ui.theme.zohoMedium
import java.math.BigDecimal
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import com.sivaram.trackyourexpense.utils.UtilityFunctions

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SummaryView(navController: NavController, viewModel: SummaryViewModel, context: Context, userId: Int){

    val getSummaryState by viewModel.getSummaryState.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.loadSummary(userId)
    }
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            when (val state = getSummaryState) {
                is GetSummaryState.Idle -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No transactions available",
                            style = TextStyle(
                                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                                fontFamily = zohoMedium
                            )
                        )
                    }
                }
                is GetSummaryState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 20.dp),
                        color = MaterialTheme.colorScheme.primary,
                        strokeWidth = 2.dp
                    )
                }
                is GetSummaryState.Success -> {
                    FinancialSummaryContent(
                        summaries = state.summary,
                        totalBalance = state.totalBalanceAmount,
                        totalExpense = state.expenseAmount,
                        totalIncome = state.incomeAmount
                    )
                }
                is GetSummaryState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = state.message,
                            style = TextStyle(
                                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                                fontFamily = zohoMedium
                            )
                        )
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FinancialSummaryContent(
    summaries: List<Summary>,
    totalBalance: BigDecimal,
    totalExpense: BigDecimal,
    totalIncome: BigDecimal
) {
    Column(modifier = Modifier.fillMaxSize()) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(vertical = 24.dp, horizontal = 20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Total balance",
                    style = TextStyle(
                        fontSize = MaterialTheme.typography.titleMedium.fontSize,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                        fontFamily = zohoMedium
                    )
                )

                Spacer(modifier = Modifier.run { height(8.dp) })

                Text(
                    text = "$totalBalance",
                    style = TextStyle(
                        fontSize = MaterialTheme.typography.titleLarge.fontSize,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = MaterialTheme.typography.titleLarge.fontWeight
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Expenses : $totalExpense",
                        style = TextStyle(
                            fontSize = MaterialTheme.typography.titleMedium.fontSize,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                            fontFamily = zohoMedium
                        )
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = "Income : $totalIncome",
                        style = TextStyle(
                            fontSize = MaterialTheme.typography.titleMedium.fontSize,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                            fontFamily = zohoMedium
                        )
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Month",
                style = TextStyle(
                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                    fontFamily = zohoMedium
                ),
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "Expenses",
                style = TextStyle(
                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                    fontFamily = zohoMedium
                ),
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
            Text(
                text = "Income",
                style = TextStyle(
                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                    fontFamily = zohoMedium
                ),
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
            Text(
                text = "Balance",
                style = TextStyle(
                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                    fontFamily = zohoMedium
                ),
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.End
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {

            val groupedByYear = summaries.groupBy { it.year }.toSortedMap(reverseOrder())

            groupedByYear.forEach { (year, yearSummaries) ->

                item {
                    Text(
                        text = year.toString(),
                        style = TextStyle(
                            fontSize = MaterialTheme.typography.titleMedium.fontSize,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                            fontFamily = zohoMedium
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.background)
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    )
                }

                items(yearSummaries.sortedByDescending { it.month }) { summary ->
                    MonthlyRow(summary = summary)
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 20.dp),
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
                    )
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthlyRow(summary: Summary) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp, vertical = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = UtilityFunctions.monthName(summary.month),
            style = TextStyle(
                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                fontFamily = zohoMedium
            ),
            modifier = Modifier.weight(1f)
        )

        Text(
            text = "${summary.totalExpense}",
            style = TextStyle(
                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                fontFamily = zohoMedium
            ),
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )

        Text(
            text = "${summary.totalIncome}",
            style = TextStyle(
                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                fontFamily = zohoMedium
            ),
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )

        Text(
            text = "${summary.totalBalance}",
            style = TextStyle(
                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                fontFamily = zohoMedium
            ),
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun SummaryViewPreview(){
    TrackYourExpenseTheme {
        SummaryView(
            navController = rememberNavController(),
            viewModel = SummaryViewModel(DatabaseRepositoryImpl()),
            context = LocalContext.current,
            userId = -1
        )
    }
}