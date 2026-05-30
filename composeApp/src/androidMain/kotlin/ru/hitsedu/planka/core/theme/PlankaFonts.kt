package ru.hitsedu.planka.core.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import ru.hitsedu.planka.R

object PlankaFonts {
    val Raleway = FontFamily(
        Font(R.font.raleway_regular, FontWeight.Normal),
        Font(R.font.raleway_bold, FontWeight.Bold),
    )

    val Syncopate = FontFamily(
        Font(R.font.syncopate_regular, FontWeight.Normal),
        Font(R.font.syncopate_bold, FontWeight.Bold),
    )
}
