package com.glichardo.vruma.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.glichardo.vruma.R

val VRUMAFont = FontFamily(
    Font(
        resId = R.font.ntype82_regular,
        weight = FontWeight.Normal
    )
)

val Typography = Typography(

    displayLarge = TextStyle(
        fontFamily = VRUMAFont,
        fontSize = 42.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 2.sp
    ),

    headlineLarge = TextStyle(
        fontFamily = VRUMAFont,
        fontSize = 30.sp,
        fontWeight = FontWeight.Normal,
        letterSpacing = 1.sp
    ),

    headlineMedium = TextStyle(
        fontFamily = VRUMAFont,
        fontSize = 24.sp,
        fontWeight = FontWeight.Normal
    ),

    titleLarge = TextStyle(
        fontFamily = VRUMAFont,
        fontSize = 20.sp,
        fontWeight = FontWeight.Normal
    ),

    bodyLarge = TextStyle(
        fontFamily = VRUMAFont,
        fontSize = 16.sp
    ),

    bodyMedium = TextStyle(
        fontFamily = VRUMAFont,
        fontSize = 14.sp
    ),

    labelLarge = TextStyle(
        fontFamily = VRUMAFont,
        fontSize = 12.sp,
        letterSpacing = 2.sp
    ),

    labelMedium = TextStyle(
        fontFamily = VRUMAFont,
        fontSize = 10.sp,
        letterSpacing = 2.sp
    )
)