package ru.hitsedu.planka.features.auth.elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ru.hitsedu.planka.core.theme.PlankaFonts
import ru.hitsedu.planka.features.auth.model.AlertState

@Composable
internal fun AuthSeparator() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(4.dp)
            .padding(horizontal = 6.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(Color.White.copy(alpha = 0.95f)),
    )
}

@Composable
internal fun AuthErrorDialog(
    alert: AlertState,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("OK", fontFamily = PlankaFonts.Raleway)
            }
        },
        title = {
            Text(
                text = alert.title,
                fontFamily = PlankaFonts.Raleway,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Text(text = alert.message, fontFamily = PlankaFonts.Raleway)
        },
    )
}
