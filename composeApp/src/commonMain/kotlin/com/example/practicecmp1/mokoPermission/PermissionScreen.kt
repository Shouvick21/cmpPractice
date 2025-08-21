package com.example.practicecmp1.mokoPermission

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.icerock.moko.permissions.DeniedAlwaysException
import dev.icerock.moko.permissions.DeniedException
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.RequestCanceledException
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import dev.icerock.moko.permissions.location.LOCATION
import dev.icerock.moko.permissions.notifications.REMOTE_NOTIFICATION
import kotlinx.coroutines.launch

@Composable
fun PermissionScreen() {
    val snackBarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val factory = rememberPermissionsControllerFactory()
    val controller = remember(factory) {
        factory.createPermissionsController()
    }
    BindEffect(controller)
    LaunchedEffect(Unit) {
        checkPermission(
            permission = Permission.REMOTE_NOTIFICATION,
            controller = controller,
            snackBarHostState = snackBarHostState
        )

        checkPermission(
            permission = Permission.LOCATION,
            controller = controller,
            snackBarHostState = snackBarHostState
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackBarHostState) }
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    scope.launch {
                        checkPermission(
                            permission = Permission.REMOTE_NOTIFICATION,
                            controller = controller,
                            snackBarHostState = snackBarHostState
                        )
                    }

                }
            ) {
                Text("Allow Notification")
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = {
                scope.launch {
                    checkPermission(
                        permission = Permission.LOCATION,
                        controller = controller,
                        snackBarHostState = snackBarHostState
                    )
                }
            }) {
                Text("Allow Location")
            }
        }
    }
}

suspend fun checkPermission(
    permission: Permission,
    controller: PermissionsController,
    snackBarHostState: SnackbarHostState
) {
    val isGranted = controller.isPermissionGranted(permission)
    if (!isGranted) {
        try {
            controller.providePermission(permission)

        } catch (e: DeniedException) {
            val result = snackBarHostState.showSnackbar(
                message = "Denied",
                actionLabel = "Open Settings",
                duration = SnackbarDuration.Short
            )
            if (result == SnackbarResult.ActionPerformed) {
                controller.openAppSettings()
            }

        } catch (e: DeniedAlwaysException) {
            val result = snackBarHostState.showSnackbar(
                message = "Permanently Denied",
                actionLabel = "Open Settings",
                duration = SnackbarDuration.Short
            )
            if (result == SnackbarResult.ActionPerformed) {
                controller.openAppSettings()
            }

        } catch (e: RequestCanceledException) {
            snackBarHostState.showSnackbar(
                message = "Request Canceled"
            )

        }

    } else {
        snackBarHostState.showSnackbar(
            message = "permission already Granted"
        )
    }

}