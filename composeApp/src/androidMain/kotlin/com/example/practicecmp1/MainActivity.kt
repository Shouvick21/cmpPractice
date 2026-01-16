package com.example.practicecmp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.practicecmp1.nativeAndroid.AndroidNativeNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
//            App()
            AndroidNativeNavigation()
        }
    }

//    override fun onTrimMemory(level: Int) {
//        super.onTrimMemory(level)
//
//        when (level) {
//            TRIM_MEMORY_UI_HIDDEN -> {
//                // App not visible → release UI-related memory
//                imageCache.clear()
//            }
//            TRIM_MEMORY_RUNNING_LOW,
//            TRIM_MEMORY_RUNNING_CRITICAL -> {
//                // Foreground but memory is tight → release caches
//                dataCache.evictAll()
//            }
//            TRIM_MEMORY_BACKGROUND,
//            TRIM_MEMORY_COMPLETE -> {
//                // Background → release almost everything
//                heavyResources = null
//            }
//        }
//    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}