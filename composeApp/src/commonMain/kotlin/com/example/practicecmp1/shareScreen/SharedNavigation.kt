package com.example.practicecmp1.shareScreen

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun SharedNavigation(
    onExitSharedScreen :()-> Unit
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = SharedRoutes.SharedScreen1
    ) {
        composable<SharedRoutes.SharedScreen1> {
            SharedScreen1(
                onNext = {
                    navController.navigate(SharedRoutes.SharedScreen2)
                }
            )
        }
        composable<SharedRoutes.SharedScreen2> {
            SharedScreen2(
                onNext = {
                    navController.navigate(SharedRoutes.SharedScreen3)

                }
            )
        }
        composable<SharedRoutes.SharedScreen3> {
            SharedScreen3(
                onNext = {
                    navController.navigate(SharedRoutes.SharedScreen4)

                }
            )
        }
        composable<SharedRoutes.SharedScreen4> {
            SharedScreen4(
                onNext = {
                    navController.navigate(SharedRoutes.SharedScreen5)

                }
            )
        }
        composable<SharedRoutes.SharedScreen5> {
            SharedScreen5(
                onNext = onExitSharedScreen
            )
        }
    }
}