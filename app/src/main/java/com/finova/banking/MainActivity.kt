//This MainActivity file is activity lifecycle and Compose entry point
package com.finova.banking

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.finova.banking.core.navigation.FinovaNavigation
import com.finova.banking.presentation.splash.SplashScreen
import com.finova.banking.ui.theme.FinovaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinovaTheme {
                FinovaNavigation()

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FinovaTheme {
        FinovaNavigation()
    }
}