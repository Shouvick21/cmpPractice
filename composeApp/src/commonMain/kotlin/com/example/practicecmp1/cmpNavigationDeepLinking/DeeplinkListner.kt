package com.example.practicecmp1.cmpNavigationDeepLinking

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.navigation.NavController
import androidx.navigation.NavUri

@Composable
fun DeepLinkListener(navController: NavController) {
    DisposableEffect(Unit){
        ExternalUriHandler.listner = {uri ->
            navController.navigate(NavUri(uri))
        }

        onDispose {
            ExternalUriHandler.listner = null
        }
    }

}