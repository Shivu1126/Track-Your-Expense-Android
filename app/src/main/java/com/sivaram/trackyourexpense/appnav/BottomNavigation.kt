package com.sivaram.trackyourexpense.appnav

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepositoryImpl
import com.sivaram.trackyourexpense.ui.charts.ChartsView
import com.sivaram.trackyourexpense.ui.home.HomeView
import com.sivaram.trackyourexpense.ui.home.HomeViewModel
import com.sivaram.trackyourexpense.ui.mainscreens.Screens
import com.sivaram.trackyourexpense.ui.profile.ProfileView
import com.sivaram.trackyourexpense.ui.profile.ProfileViewModel
import com.sivaram.trackyourexpense.ui.profile.ProfileViewModelFactory
import com.sivaram.trackyourexpense.ui.summary.SummaryView
import com.sivaram.trackyourexpense.ui.summary.SummaryViewModel
import com.sivaram.trackyourexpense.ui.summary.SummaryViewModelFactory

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun BottomNavigation(navController: NavHostController, rootNavController: NavController, homeViewModel: HomeViewModel, context: Context, userId: Int, modifier: Modifier){
    NavHost(
        navController= navController,
        startDestination = Screens.HomeView.route,
        modifier = modifier
    ){
        composable(Screens.HomeView.route) {
            HomeView(navController, rootNavController, context, userId, homeViewModel)
        }
        composable(Screens.ChartsView.route) {
            ChartsView(navController, context, userId)
        }
        composable(Screens.SummaryView.route) {
            val viewModel: SummaryViewModel = viewModel(
                factory = SummaryViewModelFactory(DatabaseRepositoryImpl(), context)
            )
            SummaryView(navController, viewModel, context, userId)
        }
        composable(Screens.ProfileView.route) {
            val viewModel: ProfileViewModel = viewModel(
                factory = ProfileViewModelFactory(DatabaseRepositoryImpl(), context)
            )
            ProfileView(navController, rootNavController, viewModel, context, userId)
        }

    }
}