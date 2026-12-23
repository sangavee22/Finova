//This screen is the login screen of the application where user login
package com.finova.banking.presentation.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.finova.banking.core.designsystem.FinovaColors
import com.finova.banking.core.designsystem.FinovaTextStyle

@Composable
fun LoginScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        TopBankLogo()
    }
}

@Composable
fun TopBankLogo() {
    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LoginTopModule()
        }
    }
}

@Composable
fun LoginTopModule() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Image(
            painter = painterResource(
                com.finova.banking.R.drawable.splashscreen_logo,
            ),
            contentDescription = "",
            contentScale = ContentScale.Fit,
            modifier = Modifier.requiredSize(45.dp),
            colorFilter = ColorFilter.tint(FinovaColors.PrimaryBlue)
        )

        // Application title
        Text(
            text = "FINOVA",
            style = FinovaTextStyle.SplashTitle,
            color = FinovaColors.LightBlue
        )

        // Application subtitle
        Text(
            text = "Smart Digital Banking",
            style = FinovaTextStyle.Body,
            color = FinovaColors.DarkBlue.copy(alpha = 0.85f)
        )
        Spacer(modifier = Modifier.padding(24.dp))

        Text(
            text = "WELCOME BACK!",
            style = FinovaTextStyle.Heading,
            color = FinovaColors.Black
        )

        Text(
            text = "Sign in to Continue",
            style = FinovaTextStyle.Body,
            color = FinovaColors.DarkBlue.copy(alpha = 0.85f)
        )
    }
}

@Composable
fun LoginInRegisterTab() {
    PrimaryTabRow(selectedTabIndex = 1) { }
}