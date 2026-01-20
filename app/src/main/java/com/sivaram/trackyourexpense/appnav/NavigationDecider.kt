package com.sivaram.trackyourexpense.appnav

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.sivaram.trackyourexpense.appconstants.NavConstants
import kotlinx.coroutines.delay

@Composable
fun NavigationDecider(
    navController: NavController,
    context: Context,
    viewModel: NavigationViewModel
){

    LaunchedEffect(true) {
        delay(3000)
        if(viewModel.isLoggedIn()) {
            navController.navigate(NavConstants.MAIN_SCREEN + "/${viewModel.getUserId()}") {
                popUpTo(NavConstants.DECIDER) {
                    inclusive = true
                }
            }
        }
        else {
            navController.navigate(NavConstants.LOGIN){
                popUpTo(NavConstants.DECIDER) {
                    inclusive = true
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = MaterialTheme.colorScheme.primaryContainer
            ),
        contentAlignment = Alignment.Center,
        content = {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    )
}