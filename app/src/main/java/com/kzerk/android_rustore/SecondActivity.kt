package com.kzerk.android_rustore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.kzerk.android_rustore.ui.theme.Android_RuStoreTheme

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val receivedText = intent.getStringExtra("EXTRA_TEXT") ?: ""
        setContent {
            Android_RuStoreTheme {
                SecondActivityScreen(receivedText)
            }
        }
    }
}

@Composable
fun SecondActivityScreen(text: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text.ifEmpty { "Текст не передан" },
            fontSize = 24.sp
        )
    }
}