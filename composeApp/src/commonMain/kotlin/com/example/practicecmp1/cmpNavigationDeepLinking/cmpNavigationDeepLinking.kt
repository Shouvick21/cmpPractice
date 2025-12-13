package com.example.practicecmp1.cmpNavigationDeepLinking

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navDeepLink
import androidx.navigation.toRoute

@Composable
fun NavRoot() {

    val navController = rememberNavController()

    DeepLinkListener(navController)
    NavHost(
        navController = navController,
        startDestination = DeepLinkScreens.List
    ) {
        composable<DeepLinkScreens.List> {

            ListScreen(
                navigateToDetails = {
                    navController.navigate(DeepLinkScreens.Details(it))
                }
            )
        }
        composable<DeepLinkScreens.Details>(
            deepLinks = listOf(
                navDeepLink {
                    this.uriPattern = "https://com.example.practicecmp1/item/{id}"
                },
                navDeepLink {
                    this.uriPattern = "poop://com.example.practicecmp1/item/{id}"
                }
            )
        ) {
            val id = it.toRoute<DeepLinkScreens.Details>().id
            ListDetailsScreen(id = id)
        }
    }
}

@Composable
fun ListScreen(
    navigateToDetails : (Int) -> Unit
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(100) {
            Text(
                modifier = Modifier.fillMaxWidth()
                    .border(1.dp, Color.Blue)
                    .clickable {
                        navigateToDetails(it)
                    }.padding(15.dp)
                ,
                text = "item -> $it"
            )
        }
    }
}

@Composable
fun ListDetailsScreen(
    id : Int
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(text = "item id is -> $id")
    }
}