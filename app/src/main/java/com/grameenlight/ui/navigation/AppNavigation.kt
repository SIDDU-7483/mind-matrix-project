package com.grameenlight.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.grameenlight.ui.screen.auth.PhoneOtpScreen
import com.grameenlight.ui.screen.auth.ProfileSetupScreen
import com.grameenlight.ui.screen.auth.SignInScreen
import com.grameenlight.ui.screen.auth.SignUpScreen
import com.grameenlight.ui.screen.auth.SplashScreen
import com.grameenlight.ui.screen.auth.WelcomeScreen
import com.grameenlight.ui.screen.energy.EnergyGoalScreen
import com.grameenlight.ui.screen.map.PoleMapScreen
import com.grameenlight.ui.screen.profile.ProfileScreen
import com.grameenlight.ui.screen.repair.RepairTrackerScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // Auth flow
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToWelcome = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToMap = {
                    navController.navigate(Screen.PoleMap.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToProfileSetup = {
                    navController.navigate(Screen.ProfileSetup.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onNavigateToSignIn = { navController.navigate(Screen.SignIn.route) },
                onNavigateToSignUp = { navController.navigate(Screen.SignUp.route) },
                onNavigateToPhoneOtp = { navController.navigate(Screen.PhoneOtp.route) },
                onNavigateToMap = {
                    navController.navigate(Screen.PoleMap.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onNavigateToProfileSetup = {
                    navController.navigate(Screen.ProfileSetup.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.SignIn.route) {
            SignInScreen(
                onNavigateToSignUp = {
                    navController.navigate(Screen.SignUp.route) {
                        popUpTo(Screen.Welcome.route)
                    }
                },
                onNavigateToPhoneOtp = { navController.navigate(Screen.PhoneOtp.route) },
                onNavigateToMap = {
                    navController.navigate(Screen.PoleMap.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToProfileSetup = {
                    navController.navigate(Screen.ProfileSetup.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.SignUp.route) {
            SignUpScreen(
                onNavigateToSignIn = {
                    navController.navigate(Screen.SignIn.route) {
                        popUpTo(Screen.Welcome.route)
                    }
                },
                onNavigateToProfileSetup = {
                    navController.navigate(Screen.ProfileSetup.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.PhoneOtp.route) {
            PhoneOtpScreen(
                onNavigateToMap = {
                    navController.navigate(Screen.PoleMap.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToProfileSetup = {
                    navController.navigate(Screen.ProfileSetup.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.ProfileSetup.route) {
            ProfileSetupScreen(
                onNavigateToMap = {
                    navController.navigate(Screen.PoleMap.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        // Main flow
        composable(Screen.PoleMap.route) {
            PoleMapScreen(
                onNavigateToRepairTracker = { navController.navigate(Screen.RepairTracker.route) },
                onNavigateToEnergyGoal = { navController.navigate(Screen.EnergyGoal.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }

        composable(Screen.RepairTracker.route) {
            RepairTrackerScreen(
                onNavigateToMap = {
                    navController.navigate(Screen.PoleMap.route) {
                        popUpTo(Screen.PoleMap.route) { inclusive = true }
                    }
                },
                onNavigateToEnergyGoal = {
                    navController.navigate(Screen.EnergyGoal.route) {
                        popUpTo(Screen.PoleMap.route)
                    }
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(Screen.PoleMap.route)
                    }
                }
            )
        }

        composable(Screen.EnergyGoal.route) {
            EnergyGoalScreen(
                onNavigateToMap = {
                    navController.navigate(Screen.PoleMap.route) {
                        popUpTo(Screen.PoleMap.route) { inclusive = true }
                    }
                },
                onNavigateToRepairTracker = {
                    navController.navigate(Screen.RepairTracker.route) {
                        popUpTo(Screen.PoleMap.route)
                    }
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route) {
                        popUpTo(Screen.PoleMap.route)
                    }
                }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateToMap = {
                    navController.navigate(Screen.PoleMap.route) {
                        popUpTo(Screen.PoleMap.route) { inclusive = true }
                    }
                },
                onNavigateToRepairTracker = {
                    navController.navigate(Screen.RepairTracker.route) {
                        popUpTo(Screen.PoleMap.route)
                    }
                },
                onNavigateToEnergyGoal = {
                    navController.navigate(Screen.EnergyGoal.route) {
                        popUpTo(Screen.PoleMap.route)
                    }
                },
                onNavigateToWelcome = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
