package com.grameenlight.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object SignIn : Screen("sign_in")
    object SignUp : Screen("sign_up")
    object PhoneOtp : Screen("phone_otp")
    object ProfileSetup : Screen("profile_setup")
    object PoleMap : Screen("pole_map")
    object RepairTracker : Screen("repair_tracker")
    object EnergyGoal : Screen("energy_goal")
    object Profile : Screen("profile")
}
