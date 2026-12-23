//Finova welcome screen UI starting screen
package com.finova.banking.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.finova.banking.R
import com.finova.banking.core.designsystem.FinovaColors
import com.finova.banking.core.designsystem.FinovaTextStyle
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(onNavigateToLogin: () -> Unit) {
    // Automatically navigate after 2 seconds
    LaunchedEffect(Unit) {
        println("Splash timer started")
        delay(2000.milliseconds)
        println("Navigating to Login")
        onNavigateToLogin()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        FinovaColors.PrimaryBlue,
                        FinovaColors.DarkBlue,
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.splashscreen_logo),
                contentDescription = "SplashScreen Logo",
                tint = FinovaColors.White,
                modifier = Modifier.size(120.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))

            // Application title
            Text(
                text = "FINOVA",
                style = FinovaTextStyle.SplashTitle,
                color = FinovaColors.White
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Application subtitle
            Text(
                text = "Smart Digital Banking",
                style = FinovaTextStyle.Body,
                color = FinovaColors.White.copy(alpha = 0.85f)
            )
        }
        Text(
            text = "Your money, your control.",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 38.dp),
            color = FinovaColors.White,
            style = FinovaTextStyle.Caption,

            )
    }

}