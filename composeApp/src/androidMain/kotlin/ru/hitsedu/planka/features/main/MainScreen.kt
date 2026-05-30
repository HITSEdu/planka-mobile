package ru.hitsedu.planka.features.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.hitsedu.planka.features.elements.PlankaPrimaryButton
import ru.hitsedu.planka.features.elements.PlankaScreenBackground
import ru.hitsedu.planka.core.theme.PlankaFonts

@Composable
fun MainScreen(onLogout: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PlankaScreenBackground)
            .padding(WindowInsets.safeDrawing.asPaddingValues()),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Text(
                text = "Main Screen",
                color = Color.White,
                fontFamily = PlankaFonts.Raleway,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Заглушка",
                color = Color.White.copy(alpha = 0.85f),
                fontFamily = PlankaFonts.Raleway,
                fontSize = 18.sp,
            )
            PlankaPrimaryButton(
                text = "Выйти",
                enabled = true,
                onClick = onLogout,
            )
        }
    }
}
