package com.example.practicecmp1.modifierPractice

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.practicecmp1.utils.PreviewWrapper
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun PracticeP() {
    Box(
        modifier = Modifier
            .size(200.dp) // parent box has fixed size
            .background(Color.Gray),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "This is a very long text that normally wouldn't fit",
            modifier = Modifier
                .wrapContentSize(unbounded = true,align = Alignment.TopStart) // let it expand freely
                .background(Color.Yellow)
        )
    }

//    Row() {
//        Row(modifier = Modifier.weight(1f)) {
//            Button(modifier = Modifier.fillMaxWidth(),onClick = {}){Text("Expnded one")}
//        }
//        Spacer(modifier = Modifier.width(10.dp))
//        Button(onClick = {}){ Text("Click") }
//    }
}

@Preview()
@Composable
fun PreviewComposable(){
    PreviewWrapper {
        PracticeP()
    }
}
