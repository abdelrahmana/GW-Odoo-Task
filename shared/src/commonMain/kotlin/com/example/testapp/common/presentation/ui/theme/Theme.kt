package com.common.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class ExtendedColorScheme(
    val material: ColorScheme,
    val main1: Color,
    val main2: Color,
    val main3: Color,
    val main4: Color,
    val main5: Color,
    val main6: Color,
    val main7: Color,
    val semantic1: Color,
    val semantic2: Color,
    val background1: Color,
    val background2: Color,
    val background3: Color,
    val text1: Color,
    val text2: Color,
    val text3: Color,
    val helper1: Color,
    val helper2: Color,
    val helper3: Color,
    val helper4: Color,
    val disabled1: Color,
    val error: Color,
    val focusColor: Color,
    val unfocusColor: Color,
    val headerTextField: Color,
    val warningColor: Color,
    val dropDownArrowColor: Color,
    val headerTextColor: Color,
    val textColor4: Color,
)

// TODO: add dark mode colors
private val DarkColorScheme =
    ExtendedColorScheme(
        material =
            darkColorScheme(
                primary = lightMainColor1,
                secondary = lightSemanticColor1,
                tertiary = lightMainColor2,
                background = lightBackgroundColor3,
            ),
        main1 = lightMainColor1,
        main2 = lightMainColor2,
        main3 = lightMainColor3,
        main4 = lightMainColor4,
        main5 = lightMainColor5,
        main6 = lightMainColor6,
        main7 = lightMainColor7,
        semantic1 = lightSemanticColor1,
        semantic2 = lightSemanticColor2,
        background1 = lightBackgroundColor1,
        background2 = lightBackgroundColor2,
        background3 = lightBackgroundColor3,
        text1 = lightTextColor1,
        text2 = lightTextColor2,
        text3 = lightTextColor3,
        helper1 = lightHelperColor1,
        helper2 = lightHelperColor2,
        helper3 = lightHelperColor3,
        helper4 = lightHelperColor4,
        disabled1 = lightDisabledColor1,
        error = lightColorError,
        focusColor = lightColorFocus,
        unfocusColor = lightColorUnFocus,
        headerTextField = lightHeaderColor,
        warningColor = lightWarningColor,
        dropDownArrowColor = dropDownArrowColor,
        headerTextColor = lightTextColor4,
        textColor4 = lightTextColor5,
    )

private val LightColorScheme =
    ExtendedColorScheme(
        material =
            lightColorScheme(
                primary = lightMainColor1,
                secondary = lightSemanticColor1,
                tertiary = lightMainColor2,
                background = lightBackgroundColor1,
            ),
        main1 = lightMainColor1,
        main2 = lightMainColor2,
        main3 = lightMainColor3,
        main4 = lightMainColor4,
        main5 = lightMainColor5,
        main6 = lightMainColor6,
        main7 = lightMainColor7,
        semantic1 = lightSemanticColor1,
        semantic2 = lightSemanticColor2,
        background1 = lightBackgroundColor1,
        background2 = lightBackgroundColor2,
        background3 = lightBackgroundColor3,
        text1 = lightTextColor1,
        text2 = lightTextColor2,
        text3 = lightTextColor3,
        helper1 = lightHelperColor1,
        helper2 = lightHelperColor2,
        helper3 = lightHelperColor3,
        helper4 = lightHelperColor4,
        disabled1 = lightDisabledColor1,
        error = lightColorError,
        focusColor = lightColorFocus,
        unfocusColor = lightColorUnFocus,
        headerTextField = lightHeaderColor,
        warningColor = lightWarningColor,
        dropDownArrowColor = dropDownArrowColor,
        headerTextColor = lightTextColor4,
        textColor4 = lightTextColor5,
    )

val CustomColorScheme = staticCompositionLocalOf { LightColorScheme }

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors =
        when (darkTheme) {
            true -> DarkColorScheme
            else -> LightColorScheme
        }

    CompositionLocalProvider(
        CustomColorScheme provides colors,
    ) {
        MaterialTheme(
            colorScheme = colors.material,
            content = content,
            typography = Typography(),
        )
    }
}
