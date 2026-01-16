package com.example.practicecmp1.nativeAndroid

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AndroidNativeNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = AndroidRoutes.Screen1
    ) {
        composable<AndroidRoutes.Screen1> {
            AndroidScreen1(
                onNext = {
                    navController.navigate(AndroidRoutes.Screen2)
                }
            )
        }
        composable<AndroidRoutes.Screen2> {
            AndroidScreen2(
                onNext = {
                    navController.navigate(AndroidRoutes.Screen3)

                }
            )
        }
        composable<AndroidRoutes.Screen3> {
            AndroidScreen3(
                onNext = {
                    navController.navigate(AndroidRoutes.Screen4)
                }
            )
        }
        composable<AndroidRoutes.Screen4> {
            AndroidScreen4(
                onNext = {
                    navController.navigate(AndroidRoutes.Screen5)

                }
            )
        }
        composable<AndroidRoutes.Screen5> {
            AndroidScreen5(
                onNext = {
                    navController.navigate(AndroidRoutes.SharedScreenEntry)

                }
            )
        }
        composable<AndroidRoutes.SharedScreenEntry> {
            SharedFeatureEntry(
                onExitSharedScreen = {
//                    navController.navigate(AndroidRoutes.Screen1){
//                        popUpTo(AndroidRoutes.Screen1) {
//                            inclusive = true
//                        }
//                    }
                    navController.popBackStack()
                }
            )
        }

    }
}

