package com.sivaram.trackyourexpense.ui.mainscreens

import com.sivaram.trackyourexpense.R
import com.sivaram.trackyourexpense.appconstants.NavConstants

sealed class Screens(
    val index: Int,
    val route: String,
    val title: String,
    val selectedIcon: Int,
    val unselectedIcon: Int
) {
    data object HomeView: Screens(0,NavConstants.HOME, "Home", R.drawable.ic_home_filled, R.drawable.ic_home)
    data object ChartsView: Screens(1,NavConstants.CHARTS,"Charts", R.drawable.ic_chart_filled, R.drawable.ic_chart)
    data object SummaryView: Screens(2,NavConstants.SUMMARY,"Reports", R.drawable.ic_summary_filled, R.drawable.ic_summary)
    data object ProfileView: Screens(3,NavConstants.PROFILE,"Profile", R.drawable.ic_user_filled, R.drawable.ic_user)
}