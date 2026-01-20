package com.sivaram.trackyourexpense.appnav

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sivaram.trackyourexpense.appconstants.NavConstants
import com.sivaram.trackyourexpense.data.remote.db.DatabaseRepositoryImpl
import com.sivaram.trackyourexpense.ui.detail.DetailView
import com.sivaram.trackyourexpense.ui.detail.DetailViewModel
import com.sivaram.trackyourexpense.ui.detail.DetailViewModelFactory
import com.sivaram.trackyourexpense.ui.home.HomeViewModel
import com.sivaram.trackyourexpense.ui.home.HomeViewModelFactory
import com.sivaram.trackyourexpense.ui.login.LoginView
import com.sivaram.trackyourexpense.ui.login.LoginViewModel
import com.sivaram.trackyourexpense.ui.login.LoginViewModelFactory
import com.sivaram.trackyourexpense.ui.mainscreens.MainScreenView
import com.sivaram.trackyourexpense.ui.mainscreens.MainScreenViewModel
import com.sivaram.trackyourexpense.ui.mainscreens.MainScreenViewModelFactory
import com.sivaram.trackyourexpense.ui.register.RegisterView
import com.sivaram.trackyourexpense.ui.register.RegisterViewModel
import com.sivaram.trackyourexpense.ui.register.RegisterViewModelFactory

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Navigation(navController: NavHostController, context: Context, modifier: Modifier) {
    NavHost(navController = navController, startDestination = NavConstants.DECIDER) {
        composable(NavConstants.DECIDER) {
            val viewModel: NavigationViewModel = viewModel(
                factory = NavigationViewModelFactory(context)
            )
            NavigationDecider(navController, context, viewModel)
        }
        composable(NavConstants.LOGIN) {
            val viewModel: LoginViewModel = viewModel(
                factory = LoginViewModelFactory(DatabaseRepositoryImpl(), context)
            )
            LoginView(navController, context, viewModel)
        }
        composable(NavConstants.REGISTER) {
            val viewModel: RegisterViewModel = viewModel(
                factory = RegisterViewModelFactory(DatabaseRepositoryImpl(), context)
            )
            RegisterView(navController, context, viewModel)
        }
        composable(
            NavConstants.MAIN_SCREEN + "/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.IntType })
        ) {
            val userId = it.arguments?.getInt("userId") ?: -1
            val bottomNavController = rememberNavController()
            val viewModel: MainScreenViewModel = viewModel(
                factory = MainScreenViewModelFactory(DatabaseRepositoryImpl(), context)
            )
            val homeViewModel: HomeViewModel = viewModel(
                factory = HomeViewModelFactory(DatabaseRepositoryImpl(), context)
            )
            MainScreenView(bottomNavController, navController, context, viewModel, homeViewModel, userId)
        }

        composable(NavConstants.DETAIL+"/{userId}/{expenseId}/{expenseDate}/{amountValue}/{description}/{categoryId}",
            arguments = listOf(
                navArgument("userId") { type = NavType.IntType },
                navArgument("expenseId") { type = NavType.IntType },
                navArgument("expenseDate") { type = NavType.StringType },
                navArgument("amountValue") { type = NavType.StringType },
                navArgument("description") { type = NavType.StringType },
                navArgument("categoryId") { type = NavType.IntType }
            )
        ) {
            val userId = it.arguments?.getInt("userId") ?: -1
            val expenseId = it.arguments?.getInt("expenseId") ?: -1
            val expenseDate = it.arguments?.getString("expenseDate") ?: ""
            val amountValue = it.arguments?.getString("amountValue") ?: ""
            val description = it.arguments?.getString("description") ?: ""
            val categoryId = it.arguments?.getInt("categoryId") ?: -1

            val viewModel: DetailViewModel = viewModel(
                factory = DetailViewModelFactory(DatabaseRepositoryImpl(), context)
            )

            DetailView(
                navController,
                context,
                modifier,
                viewModel,
                expenseId,
                userId,
                expenseDate,
                amountValue,
                description,
                categoryId
            )
        }
    }
}