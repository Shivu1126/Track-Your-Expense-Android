package com.sivaram.trackyourexpense.ui.detail

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepositoryImpl
import com.sivaram.trackyourexpense.data.remote.state.AddCategoryState
import com.sivaram.trackyourexpense.data.remote.state.DeleteExpenseState
import com.sivaram.trackyourexpense.data.remote.state.GetCategoryState
import com.sivaram.trackyourexpense.data.remote.state.UpdateExpenseState
import com.sivaram.trackyourexpense.ui.theme.TrackYourExpenseTheme
import com.sivaram.trackyourexpense.ui.theme.zohoMedium
import com.sivaram.trackyourexpense.ui.theme.zohoRegular
import com.sivaram.trackyourexpense.ui.theme.zohoSemiBold
import com.sivaram.trackyourexpense.utils.UtilityFunctions
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DetailView(
    navController: NavController,
    context: Context,
    modifier: Modifier,
    viewModel: DetailViewModel,
    expenseId: Int,
    userId: Int,
    expenseDate: String,
    amountValue: String,
    description: String,
    categoryId: Int
) {
    val isExpense = amountValue.startsWith("-")

    var name by rememberSaveable { mutableStateOf(description) }
    var amount by rememberSaveable { mutableStateOf(if (isExpense) amountValue.drop(1) else amountValue) }
    var selectedDate by rememberSaveable { mutableStateOf(LocalDate.parse(expenseDate)) }
    var selectedType by rememberSaveable { mutableStateOf(if (isExpense) "Expense" else "Income") }
    var selectedCategory by rememberSaveable { mutableStateOf<String?>(null) }
    var selectedCategoryId by rememberSaveable { mutableIntStateOf(categoryId) }

    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    var showCategoryDialog by rememberSaveable { mutableStateOf(false) }

    val addCategoryState by viewModel.addCategoryState.collectAsState()

    val categoriesState by viewModel.categoriesState.collectAsState()

    val updateExpenseState by viewModel.updateExpenseState.collectAsState()

    val deleteExpenseState by viewModel.deleteExpenseState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadCategories(userId)
    }

    val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicTextField(
                    value = name.trim(),
                    onValueChange = { name = it.trim() },
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.onSurfaceVariant),
                    textStyle = TextStyle(
                        fontFamily = zohoRegular,
                        fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                        fontWeight = MaterialTheme.typography.headlineSmall.fontWeight,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    singleLine = true,
                    decorationBox = { innerTextField ->
                        if (name.isEmpty()) {
                            Text(
                                text = "$selectedType Name",
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                                    fontWeight = MaterialTheme.typography.headlineSmall.fontWeight,
                                    fontFamily = zohoRegular,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                                        alpha = 0.5f
                                    )
                                )
                            )
                        }
                        innerTextField()
                    }
                )
            }

            HorizontalDivider()

            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                ) {
                    Button(
                        onClick = { selectedType = "Expense" },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        shape = RoundedCornerShape(
                            topStart = 14.dp,
                            bottomStart = 14.dp,
                            topEnd = 0.dp,
                            bottomEnd = 0.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedType == "Expense")
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surface,
                            contentColor = if (selectedType == "Expense")
                                MaterialTheme.colorScheme.onPrimaryContainer
                            else
                                MaterialTheme.colorScheme.onSurface
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 0.dp,
                            pressedElevation = 0.dp
                        ),
                        border = BorderStroke(
                            1.dp, color = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(
                            text = "Expense",
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = zohoSemiBold
                        )
                    }
                    Button(
                        onClick = { selectedType = "Income" },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        shape = RoundedCornerShape(
                            topStart = 0.dp,
                            bottomStart = 0.dp,
                            topEnd = 14.dp,
                            bottomEnd = 14.dp
                        ),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedType == "Income")
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surface,
                            contentColor = if (selectedType == "Income")
                                MaterialTheme.colorScheme.onPrimaryContainer
                            else
                                MaterialTheme.colorScheme.onSurface
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 0.dp,
                            pressedElevation = 0.dp
                        ),
                        border = BorderStroke(
                            1.dp, color = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(
                            text = "Income",
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = zohoSemiBold
                        )
                    }
                }

                OutlinedTextField(
                    value = amount,
                    onValueChange = { newValue ->
                        if (newValue.isEmpty() || newValue.matches(Regex("^\\d{0,10}(\\.\\d{0,2})?$"))) {
                            amount = newValue
                        }
                    },
                    label = {
                        Text(
                            text = "Amount",
                            style = TextStyle(
                                fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                                fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                                fontFamily = zohoMedium,
                            )
                        )
                    },
                    leadingIcon = {
                        Text(
                            text = "₹",
                            style = TextStyle(
                                fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                                fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                                fontFamily = zohoMedium,
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )

                OutlinedTextField(
                    value = selectedDate.format(dateFormatter),
                    onValueChange = { },
                    label = {
                        Text(
                            text = "Date",
                            style = TextStyle(
                                fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                                fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                                fontFamily = zohoMedium,
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,
                    trailingIcon = {
                        TextButton(onClick = { showDatePicker = true }) {
                            Text(
                                text = "Pick Date",
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                                    fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                                    fontFamily = zohoMedium,
                                )
                            )
                        }
                    },
                    textStyle = TextStyle(
                        fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                        fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                        fontFamily = zohoMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )

                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Select Category",
                            style = TextStyle(
                                fontSize = MaterialTheme.typography.labelMedium.fontSize,
                                fontWeight = MaterialTheme.typography.labelMedium.fontWeight,
                                fontFamily = zohoMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        when (val state = categoriesState) {
                            is GetCategoryState.Error -> {
                                Toast.makeText(context, state.message, Toast.LENGTH_SHORT)
                                    .show()
                            }

                            GetCategoryState.Idle -> {

                            }

                            GetCategoryState.Loading -> {

                            }

                            is GetCategoryState.Success -> {
                                state.categories.forEach { category ->
                                    FilterChip(
                                        selected = selectedCategoryId == category.id,
                                        onClick = {
                                            selectedCategory = category.name
                                            selectedCategoryId = category.id
                                        },
                                        label = {
                                            Text(
                                                text = category.name,
                                                style = TextStyle(
                                                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                                                    fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                                                    fontFamily = zohoMedium,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            )
                                        }
                                    )
                                }
                            }
                        }

                        FilterChip(
                            selected = false,
                            onClick = { showCategoryDialog = true },
                            label = { Icon(Icons.Default.Add, contentDescription = "Add") },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                Button(
                    onClick = {
                        viewModel.deleteExpense(expenseId, userId)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp),
                    enabled = name.trim().isNotEmpty() && amount.isNotEmpty(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    when (val state = deleteExpenseState) {
                        is DeleteExpenseState.Error -> {
                            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                            viewModel.resetDeleteExpenseState()
                        }

                        DeleteExpenseState.Idle -> {
                            Text(
                                text = "Delete",
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                                    fontWeight = MaterialTheme.typography.bodyLarge.fontWeight,
                                    fontFamily = zohoMedium,
                                    color = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }

                        DeleteExpenseState.Loading -> {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        is DeleteExpenseState.Success -> {
                            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                            viewModel.resetDeleteExpenseState()
                            navController.popBackStack()
                        }
                    }
                }
                Button(
                    onClick = {
                        if (UtilityFunctions.isValidAmount(amount)) {
                            if (selectedType == "Expense")
                                amount = "-$amount"
                            viewModel.updateExpense(
                                expenseId,
                                userId,
                                selectedCategoryId,
                                amount,
                                selectedDate.toString(),
                                name
                            )
                        } else {
                            Toast.makeText(context, "Invalid Amount", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp),
                    enabled = name.trim().isNotEmpty() && amount.isNotEmpty(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    when (val state = updateExpenseState) {
                        is UpdateExpenseState.Error -> {
                            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                            viewModel.resetUpdateExpenseState()
                        }

                        UpdateExpenseState.Idle -> {
                            Text(
                                text = "Update",
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                                    fontWeight = MaterialTheme.typography.bodyLarge.fontWeight,
                                    fontFamily = zohoMedium,
                                    color = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }

                        UpdateExpenseState.Loading -> {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        is UpdateExpenseState.Success -> {
                            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                            viewModel.resetUpdateExpenseState()
                            navController.popBackStack()
                        }
                    }
                }
            }
        }
    }

    if (showDatePicker) {

        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDate
                .atTime(12, 0)
                .atZone(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli(),
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    return utcTimeMillis <= System.currentTimeMillis()
                }
            }
        )
        val millis = datePickerState.selectedDateMillis!!
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        selectedDate = Instant.ofEpochMilli(millis)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                    }
                    showDatePicker = false
                }) {
                    Text(
                        text = "OK",
                        style = TextStyle(
                            fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                            fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                            fontFamily = zohoMedium,
                        )
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(
                        text = "Cancel",
                        style = TextStyle(
                            fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                            fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                            fontFamily = zohoMedium,
                        )
                    )
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showCategoryDialog) {
        var newCategory by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { },
            title = {
                Text(
                    text = "Add New Category",
                    style = TextStyle(
                        fontSize = MaterialTheme.typography.titleMedium.fontSize,
                        fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                        fontFamily = zohoMedium,
                    )
                )
            },
            text = {
                OutlinedTextField(
                    value = newCategory,
                    onValueChange = { newCategory = it },
                    label = {
                        Text(
                            text = "Category Name",
                            style = TextStyle(
                                fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                                fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                                fontFamily = zohoMedium,
                            )
                        )
                    },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    enabled = addCategoryState !is AddCategoryState.Loading,
                    onClick = {
                        if (newCategory.trim().isNotEmpty()) {
                            viewModel.addCategory(newCategory, userId)
                        }
                    }
                ) {
                    when (val state = addCategoryState) {
                        is AddCategoryState.Error -> {
                            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                            viewModel.resetAddCategoryState()
                        }

                        AddCategoryState.Idle -> {
                            Text(
                                text = "Add",
                                style = TextStyle(
                                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                                    fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                                    fontFamily = zohoMedium,
                                )
                            )
                        }

                        AddCategoryState.Loading -> {

                        }

                        is AddCategoryState.Success -> {
                            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                            viewModel.loadCategories(userId)
                            newCategory = ""
                            showCategoryDialog = false
                            viewModel.resetAddCategoryState()
                        }
                    }
                }
            },
            dismissButton = {
                TextButton(
                    enabled = addCategoryState !is AddCategoryState.Loading,
                    onClick = { showCategoryDialog = false }
                ) {
                    Text(
                        text = "Cancel",
                        style = TextStyle(
                            fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                            fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                            fontFamily = zohoMedium,
                        )
                    )
                }
            }
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun DetailViewPreview() {
    TrackYourExpenseTheme {
        DetailView(
            navController = rememberNavController(),
            context = LocalContext.current,
            viewModel = DetailViewModel(DatabaseRepositoryImpl()),
            modifier = Modifier,
            userId = -1,
            expenseId = -1,
            expenseDate = "2026-01-19",
            amountValue = "-931.31",
            description = "oimrbt",
            categoryId = -1
        )
    }
}