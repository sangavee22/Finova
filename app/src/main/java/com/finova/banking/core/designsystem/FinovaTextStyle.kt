package com.finova.banking.core.designsystem

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object FinovaTextStyle{

    val SplashTitle = TextStyle(
        fontFamily = FinovaFontFamily,
        fontSize = 36.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 5.sp
    )

    val ScreenTitle = TextStyle(
        fontFamily = FinovaFontFamily,
        fontSize = 26.sp,
        fontWeight = FontWeight.SemiBold
    )

    val Heading = TextStyle(
        fontFamily = FinovaFontFamily,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold
    )

    val Body = TextStyle(
        fontFamily = FinovaFontFamily,
        fontSize = 16.sp,
        fontWeight = FontWeight.Normal
    )

    val Caption = TextStyle(
        fontFamily = FinovaFontFamily,
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal
    )

    val Button = TextStyle(
        fontFamily = FinovaFontFamily,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium
    )
}