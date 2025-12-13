package com.demo1.practice.AndroidBasics.sharedViewModel.manualWay

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NavigationCV() {

    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "FirstScreen",
    ){
        composable("FirstScreen")  {navBackStackEntry ->
            val parentEntry = remember(navBackStackEntry) {
                navController.getBackStackEntry("FirstScreen")
            }
            val viewModel: SampleViewModel = koinViewModel(viewModelStoreOwner =  parentEntry)

            FirstScreenSv(viewModel, nextScreen = {
                navController.navigate("SecondScreen")
            })
        }
        composable("SecondScreen")  {navBackStackEntry ->
            val parentEntry = remember(navBackStackEntry) {
                navController.getBackStackEntry("SecondScreen")
            }
            val viewModel: SampleViewModel = koinViewModel(viewModelStoreOwner =  parentEntry)
            SecondScreenSv(viewModel, nextScreen = {navController.navigate("ThirdScreen")})

        }
        composable("ThirdScreen")  {navBackStackEntry ->
            val parentEntry = remember(navBackStackEntry) {
                navController.getBackStackEntry("FirstScreen")
            }
            val viewModel: SampleViewModel = koinViewModel(viewModelStoreOwner =  parentEntry)

            ThirdScreenSv(viewModel, nextScreen = {navController.navigate("FirstScreen")})
        }
    }
}