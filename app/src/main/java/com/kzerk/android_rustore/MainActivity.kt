package com.kzerk.android_rustore

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.kzerk.android_rustore.ui.theme.Android_RuStoreTheme
import com.kzerk.android_rustore.utils.ValidatorResult
import com.kzerk.android_rustore.utils.validatePhoneNumber
import com.kzerk.android_rustore.utils.validateText

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_RuStoreTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainActivityScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainActivityScreen(modifier: Modifier = Modifier) {

    val context = LocalContext.current
    var input by rememberSaveable { mutableStateOf("") }
    var error by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            modifier = modifier.fillMaxWidth(),
            value = input,
            onValueChange = {
                input = it
                error = ""
            },
            label = {
                Text(text = "Введите текст или номер телефона")
            },
            isError = error.isNotEmpty(),
            supportingText = {
                if (error.isNotEmpty()) {
                    Text(text = error)
                }
            }
        )

        Button(
            modifier = modifier.fillMaxWidth(),
            onClick = {
                when (val validData = validateText(input)) {
                    is ValidatorResult.Valid -> {
                        val intent = Intent(context, SecondActivity::class.java).apply {
                            putExtra("EXTRA_TEXT", input)
                        }
                        context.startActivity(intent)
                    }

                    is ValidatorResult.Invalid -> {
                        error = validData.error
                    }
                }
            }
        ) {
            Text(text = "Открыть вторую Activity")
        }

        Button(
            modifier = modifier.fillMaxWidth(),
            onClick = {
                when (val validData = validatePhoneNumber(input)) {
                    is ValidatorResult.Valid -> {
                        val intent = Intent(Intent.ACTION_DIAL).apply {
                            data = "tel:$input".toUri()
                        }
                        context.startActivity(intent)
                    }

                    is ValidatorResult.Invalid -> {
                        error = validData.error
                    }
                }
            }
        ) {
            Text(text = "Позвонить другу")
        }

        Button(
            modifier = modifier.fillMaxWidth(),
            onClick = {
                when (val validData = validateText(input)) {
                    is ValidatorResult.Valid -> {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, input)
                        }
                        context.startActivity(Intent.createChooser(intent, "Поделиться через ..."))
                    }

                    is ValidatorResult.Invalid -> {
                        error = validData.error
                    }
                }
            }
        ) {
            Text(text = "Поделиться текстом")
        }
    }
}