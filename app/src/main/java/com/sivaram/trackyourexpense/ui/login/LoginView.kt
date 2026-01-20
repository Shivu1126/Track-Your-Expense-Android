package com.sivaram.trackyourexpense.ui.login

import android.annotation.SuppressLint
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.sivaram.trackyourexpense.R
import com.sivaram.trackyourexpense.appconstants.NavConstants
import com.sivaram.trackyourexpense.data.local.SessionManager
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepositoryImpl
import com.sivaram.trackyourexpense.data.remote.state.LoginState
import com.sivaram.trackyourexpense.ui.theme.TrackYourExpenseTheme
import com.sivaram.trackyourexpense.ui.theme.zohoBold
import com.sivaram.trackyourexpense.ui.theme.zohoRegular
import com.sivaram.trackyourexpense.ui.theme.zohoSemiBold
import com.sivaram.trackyourexpense.utils.UtilityFunctions

@Composable
fun LoginView(
    navController: NavController,
    context: Context,
    viewModel: LoginViewModel
){

    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    val loginState by viewModel.loginState.collectAsState()
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Track Your Expense",
                    style = TextStyle(
                        fontFamily = zohoBold,
                        fontSize = MaterialTheme.typography.headlineLarge.fontSize,
                        fontWeight = MaterialTheme.typography.headlineLarge.fontWeight
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = "Login to your account",
                    style = TextStyle(
                        fontFamily = zohoRegular,
                        fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                        fontWeight = MaterialTheme.typography.bodyLarge.fontWeight
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text(
                    text = "Enter email",
                    style = TextStyle(
                        fontFamily = zohoRegular,
                        fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                        fontWeight = MaterialTheme.typography.bodyMedium.fontWeight
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                textStyle = TextStyle(
                    fontFamily = zohoRegular,
                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                    fontWeight = MaterialTheme.typography.bodyMedium.fontWeight
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text(
                    text = "Enter password",
                    style = TextStyle(
                        fontFamily = zohoRegular,
                        fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                        fontWeight = MaterialTheme.typography.bodyMedium.fontWeight
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ) },
                singleLine = true,
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = {
                        passwordVisible = !passwordVisible
                    }) {
                        Icon(
                            painter = painterResource(
                                if(passwordVisible)R.drawable.ic_password_show
                                else R.drawable.ic_password_hide
                            ),
                            contentDescription = "Password Visibility",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                textStyle = TextStyle(
                    fontFamily = zohoRegular,
                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                    fontWeight = MaterialTheme.typography.bodyMedium.fontWeight
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                enabled = loginState !is LoginState.Loading,
                onClick = {
                    if(email.isEmpty() || password.isEmpty()) {
                        Toast.makeText(context, "Please fill all field", Toast.LENGTH_SHORT).show()
                    }
                    else if(!UtilityFunctions.isValidEmail(email)) {
                        Toast.makeText(context, "Please enter valid email", Toast.LENGTH_SHORT)
                            .show()
                    }
                    else if(password.length < 8) {
                        Toast.makeText(
                            context,
                            "Password should be minimum 8 characters",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    else{
                        viewModel.login(email, password)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                    disabledContentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f)
                )
            ) {
                when(val state = loginState){
                    is LoginState.Error -> {
                        Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                        viewModel.resetLoginState()
                    }
                    LoginState.Idle -> {
                        Text(
                            text = "Login",
                            style = TextStyle(
                                fontFamily = zohoRegular,
                                fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                                fontWeight = MaterialTheme.typography.bodyLarge.fontWeight
                            ),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    LoginState.Loading -> {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(22.dp),
                            strokeWidth = 4.dp
                        )
                    }
                    is LoginState.Success -> {
                        viewModel.onLoginSuccess(state.userId)
                        Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                        if(state.userId>0){
                            navController.navigate(NavConstants.MAIN_SCREEN + "/${state.userId}"){
                                popUpTo(NavConstants.LOGIN){
                                    inclusive = true
                                }
                            }
                        }
                        viewModel.resetLoginState()
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            TextButton(
                onClick = {
                    navController.navigate(NavConstants.REGISTER)
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(
                    text = "Don't have an account? Sign up",
                    style = TextStyle(
                        fontFamily = zohoSemiBold,
                        fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                        fontWeight = MaterialTheme.typography.bodyMedium.fontWeight,
                        color = MaterialTheme.colorScheme.primary
                    ),
                )
            }
        }
    }
}


@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun LoginViewPreview(){
    TrackYourExpenseTheme {
        LoginView(
            navController = rememberNavController(),
            context = LocalContext.current,
            viewModel = LoginViewModel(DatabaseRepositoryImpl(), SessionManager(LocalContext.current))
        )
    }
}