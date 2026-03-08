package com.common.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.Font
import testapp.shared.generated.resources.Res
import testapp.shared.generated.resources.roboto_flex

@OptIn(ExperimentalResourceApi::class)
@Composable
fun RobotoFlexFontFamily(): FontFamily =
    FontFamily(
        Font(Res.font.roboto_flex),
    )

@Composable
fun Typography(): Typography =
    Typography(
        displayLarge =
            TextStyle(
                fontFamily = RobotoFlexFontFamily(),
                fontWeight = FontWeight.Normal,
                fontSize = 48.sp,
                lineHeight = 48.sp,
                letterSpacing = 0.sp,
            ),
        displaySmall =
            TextStyle(
                fontFamily = RobotoFlexFontFamily(),
                fontWeight = FontWeight.Normal,
                fontSize = 35.sp,
                lineHeight = 35.sp,
                letterSpacing = 0.sp,
            ),
        headlineLarge =
            TextStyle(
                fontFamily = RobotoFlexFontFamily(),
                fontWeight = FontWeight.Normal,
                fontSize = 28.sp,
                lineHeight = 28.sp,
                letterSpacing = 0.sp,
            ),
        headlineMedium =
            TextStyle(
                fontFamily = RobotoFlexFontFamily(),
                fontWeight = FontWeight.Normal,
                fontSize = 20.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.sp,
            ),
        headlineSmall =
            TextStyle(
                fontFamily = RobotoFlexFontFamily(),
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.sp,
            ),
        labelLarge =
            TextStyle(
                fontFamily = RobotoFlexFontFamily(),
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.sp,
            ),
        labelMedium =
            TextStyle(
                fontFamily = RobotoFlexFontFamily(),
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                lineHeight = 14.sp,
                letterSpacing = 0.sp,
            ),
        labelSmall =
            TextStyle(
                fontFamily = RobotoFlexFontFamily(),
                fontWeight = FontWeight.Normal,
                fontSize = 11.sp,
                lineHeight = 11.sp,
                letterSpacing = 0.sp,
            ),
    )

val Typography.labelExtraSmall: TextStyle
    @Composable
    get() =
        TextStyle(
            fontFamily = RobotoFlexFontFamily(),
            fontWeight = FontWeight.Normal,
            fontSize = 10.sp,
            lineHeight = 10.sp,
            letterSpacing = 0.sp,
        )
