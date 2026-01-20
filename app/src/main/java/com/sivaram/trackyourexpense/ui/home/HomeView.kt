package com.sivaram.trackyourexpense.ui.home

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sivaram.trackyourexpense.R
import com.sivaram.trackyourexpense.data.remote.dto.GroupedTransactions
import com.sivaram.trackyourexpense.data.remote.dto.Transaction
import com.sivaram.trackyourexpense.ui.theme.TrackYourExpenseTheme
import com.sivaram.trackyourexpense.ui.theme.zohoMedium
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepositoryImpl
import java.math.BigDecimal
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.draw.rotate
import androidx.navigation.compose.rememberNavController
import com.sivaram.trackyourexpense.appconstants.NavConstants
import com.sivaram.trackyourexpense.data.remote.state.GetExpenseState
import com.sivaram.trackyourexpense.utils.UtilityFunctions

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeView(
    navController: NavController,
    rootNavController: NavController,
    context: Context,
    userId: Int,
    viewModel: HomeViewModel
){

    val getExpenseState by viewModel.getExpenseState.collectAsState()
    val monthYear by viewModel.monthYearState.collectAsState()

    var showPicker by rememberSaveable { mutableStateOf(false) }
    var selectedYear = monthYear.year
    var selectedMonth = monthYear.month

    var expenseAmount by rememberSaveable { mutableStateOf(BigDecimal.ZERO.toString()) }
    var incomeAmount by rememberSaveable { mutableStateOf(BigDecimal.ZERO.toString()) }
    var totalBalanceAmount by rememberSaveable { mutableStateOf(BigDecimal.ZERO.toString()) }

    LaunchedEffect(Unit) {
        Log.d("HomeView", "LaunchedEffect triggered: USER ID - $userId")
        Log.d("selected year", "$selectedYear")
        Log.d("selected month", "$selectedMonth")
        viewModel.loadExpenses(
            userId,
            selectedMonth,
            selectedYear
        )
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.primaryContainer),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
                    modifier = Modifier
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                        .clickable(
                            onClick = {
                                showPicker = true
                            }
                        )
                ) {
                    Text(
                        text = "$selectedYear",
                        style = TextStyle(
                            fontSize = MaterialTheme.typography.titleMedium.fontSize,
                            fontFamily = zohoMedium,
                            fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                        )
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = UtilityFunctions.monthName(selectedMonth),
                            style = TextStyle(
                                fontSize = MaterialTheme.typography.titleLarge.fontSize,
                                fontFamily = zohoMedium,
                                fontWeight = MaterialTheme.typography.titleLarge.fontWeight,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                        Icon(
                            painter = painterResource(id = R.drawable.ic_arrow_down),
                            contentDescription = "Arrow Down",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                        )
                    }
                }
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    modifier = Modifier.padding(vertical = 8.dp)
                ) {
                    item {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(
                                12.dp,
                                Alignment.CenterVertically
                            ),
                            modifier = Modifier.padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = "Expense",
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                    fontFamily = zohoMedium,
                                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                )
                            )
                            Text(
                                text = expenseAmount,
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                    fontFamily = zohoMedium,
                                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }
                    item {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(
                                12.dp,
                                Alignment.CenterVertically
                            ),
                            modifier = Modifier.padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = "Income",
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                    fontFamily = zohoMedium,
                                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                )
                            )
                            Text(
                                text = incomeAmount,
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                    fontFamily = zohoMedium,
                                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }
                    item {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(
                                12.dp,
                                Alignment.CenterVertically
                            ),
                            modifier = Modifier.padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = "Total Balance",
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                    fontFamily = zohoMedium,
                                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                )
                            )
                            Text(
                                text = totalBalanceAmount,
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                    fontFamily = zohoMedium,
                                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }

                }
            }
            when(val state = getExpenseState){
                is GetExpenseState.Error -> {
                    Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                }
                GetExpenseState.Idle -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No transactions available")
                    }
                }
                GetExpenseState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                is GetExpenseState.Success -> {
                    val transactions = (getExpenseState as GetExpenseState.Success).transactions
                    val groupedTransactions = remember(transactions) {
                        groupTransactionsByDate(transactions)
                    }

                    expenseAmount = state.expenseAmount.toString()
                    incomeAmount = state.incomeAmount.toString()
                    totalBalanceAmount = state.totalBalanceAmount.toString()

                    if (groupedTransactions.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("No transactions found")
                        }
                    } else {

                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            items(groupedTransactions) { group ->
                                TransactionDayGroup(group, rootNavController)
                            }
                        }
                    }
                }
            }
        }
        if (showPicker) {
            MonthPicker(
                currentMonth = selectedMonth,
                currentYear = selectedYear,
                confirmButtonClicked = { month, year ->
                    selectedMonth = month
                    selectedYear = year
                    viewModel.loadExpenses(
                        userId,
                        month,
                        year
                    )
                    showPicker = false
                },
                cancelClicked = { showPicker = false }
            )
        }
    }
}


@Composable
fun TransactionItem(transaction: Transaction, rootNavController: NavController) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(
                onClick = {
                    rootNavController.navigate(NavConstants.DETAIL
                        +"/${transaction.userId}/${transaction.id}/${transaction.expenseDate}/${transaction.amount}/${transaction.description}/${transaction.categoryId}"
                    )
                }
            ),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(getIconBackgroundColor(transaction)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = transaction.categoryName.first().toString(),
                    style = TextStyle(
                        color = MaterialTheme.colorScheme.surface,
                        fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                        fontSize = MaterialTheme.typography.titleMedium.fontSize,
                        fontFamily = zohoMedium
                    ),
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = transaction.categoryName,
                style = TextStyle(
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                    fontFamily = zohoMedium,
                    color = MaterialTheme.colorScheme.onSurface
                ),
                modifier = Modifier.weight(1f)
                    .padding(start = 20.dp),
                maxLines = 1,
            )

            val isExpense = transaction.amount < BigDecimal.ZERO
            Text(
                text = transaction.amount.toString(),
                style = TextStyle(
                    fontFamily = zohoMedium,
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                    color = if (isExpense) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.primary
                )
            )
        }
    }
}

@Composable
fun TransactionDayGroup(group: GroupedTransactions, rootNavController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${group.date}  ${group.dayName}",
                style = TextStyle(
                    fontFamily = zohoMedium,
                    fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ),
            )

            val isExpense = group.totalAmount < BigDecimal.ZERO
            Text(
                text = if (isExpense) "Expenses: ${group.totalAmount.abs()}"
                else "Income: ${group.totalAmount}",
                style = TextStyle(
                    fontFamily = zohoMedium,
                    fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ),
            )
        }

        group.transactions.forEach { transaction ->
            TransactionItem(transaction, rootNavController)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MonthPicker(
    currentMonth: Int,
    currentYear: Int,
    confirmButtonClicked: (Int, Int) -> Unit,
    cancelClicked: () -> Unit
) {

    val months = listOf(
        "JAN", "FEB", "MAR", "APR", "MAY", "JUN",
        "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"
    )

    var selectedMonth by remember(currentMonth-1) {
        mutableStateOf(months[currentMonth-1])
    }

    var year by remember(currentYear) {
        mutableIntStateOf(currentYear)
    }

    val colorScheme = MaterialTheme.colorScheme

    AlertDialog(
        onDismissRequest = cancelClicked,
        shape = RoundedCornerShape(12.dp),
        containerColor = colorScheme.surface,
        title = {},
        text = {

            Column {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Rounded.KeyboardArrowDown,
                        contentDescription = "Previous Year",
                        tint = colorScheme.onSurface,
                        modifier = Modifier
                            .size(36.dp)
                            .rotate(90f)
                            .clickable { year-- }
                    )

                    Text(
                        text = year.toString(),
                        modifier = Modifier.padding(horizontal = 20.dp),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onSurface
                    )

                    Icon(
                        imageVector = Icons.Rounded.KeyboardArrowDown,
                        contentDescription = "Next Year",
                        tint = colorScheme.onSurface,
                        modifier = Modifier
                            .size(36.dp)
                            .rotate(-90f)
                            .clickable { year++ }
                    )
                }

                /** MONTH GRID **/
                Card(
                    modifier = Modifier
                        .padding(top = 24.dp)
                        .fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = colorScheme.surfaceVariant
                    )
                ) {
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        months.forEach { month ->

                            val isSelected = selectedMonth == month

                            val animatedSize by animateDpAsState(
                                targetValue = if (isSelected) 56.dp else 0.dp,
                                animationSpec = tween(
                                    durationMillis = 300,
                                    easing = LinearOutSlowInEasing
                                ),
                                label = "MonthSelection"
                            )

                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .clickable { selectedMonth = month },
                                contentAlignment = Alignment.Center
                            ) {

                                if (isSelected) {
                                    Box(
                                        modifier = Modifier
                                            .size(animatedSize)
                                            .background(
                                                color = colorScheme.primary,
                                                shape = CircleShape
                                            )
                                    )
                                }

                                Text(
                                    text = month,
                                    color = if (isSelected)
                                        colorScheme.onPrimary
                                    else
                                        colorScheme.onSurface,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                confirmButtonClicked(
                    months.indexOf(selectedMonth) + 1,
                    year
                )
            }) {
                Text(
                    text = "OK",
                    color = colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )
            }
        },
        dismissButton = {
            TextButton(onClick = cancelClicked) {
                Text(
                    text = "Cancel",
                    color = colorScheme.onSurface,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    )
}

fun groupTransactionsByDate(transactions: List<Transaction>): List<GroupedTransactions> {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    val displayDateFormat = SimpleDateFormat("dd MMM", Locale.getDefault())
    val dayFormat = SimpleDateFormat("EEEE", Locale.getDefault())

    return transactions
        .groupBy { it.expenseDate }
        .map { (dateString, transactionList) ->
            val date = dateFormat.parse(dateString)
            val displayDate = displayDateFormat.format(date!!)
            val dayName = dayFormat.format(date)
            val total = transactionList.sumOf { it.amount }

            GroupedTransactions(
                date = displayDate,
                dayName = dayName,
                transactions = transactionList,
                totalAmount = total
            )
        }
        .sortedByDescending {
            dateFormat.parse(it.transactions.first().expenseDate)
        }
}
fun getIconBackgroundColor(transaction: Transaction): Color {
    val colors = listOf(
        Color(0xFFF48FB1),
        Color(0xFFFFD54F),
        Color(0xFF81D4FA),
        Color(0xFFCE93D8),
        Color(0xFFA5D6A7),
    )
    return colors[transaction.categoryId % colors.size]
}
@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun HomeViewPreview(){
    TrackYourExpenseTheme {
        HomeView(
            navController = rememberNavController(),
            rootNavController = rememberNavController(),
            context = LocalContext.current, userId = -1,
            viewModel = HomeViewModel(DatabaseRepositoryImpl())
        )
    }
}
