package ru.hitsedu.planka.features.auth.elements

import androidx.compose.foundation.clickable
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.hitsedu.planka.core.theme.PlankaFonts

private val FieldStroke = Color.White.copy(alpha = 0.95f)

@Composable
internal fun AuthTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = label,
            color = Color.White,
            fontFamily = PlankaFonts.Raleway,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )
        AuthInputContainer {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation = visualTransformation,
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    fontFamily = PlankaFonts.Raleway,
                    color = Color.White,
                ),
                cursorBrush = SolidColor(Color.White),
            )
        }
    }
}

@Composable
internal fun AuthPasswordField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    showPassword: Boolean,
    onToggleVisibility: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = label,
            color = Color.White,
            fontFamily = PlankaFonts.Raleway,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )
        AuthInputContainer(
            trailingContent = {
                Spacer(Modifier.width(12.dp))
                Text(
                    text = if (showPassword) "Скрыть" else "Показать",
                    color = Color.White.copy(alpha = 0.82f),
                    fontFamily = PlankaFonts.Raleway,
                    modifier = Modifier.clickable(onClick = onToggleVisibility),
                )
            },
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.weight(1f),
                singleLine = true,
                visualTransformation = if (showPassword) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    fontFamily = PlankaFonts.Raleway,
                    color = Color.White,
                ),
                cursorBrush = SolidColor(Color.White),
            )
        }
    }
}

@Composable
private fun AuthInputContainer(
    trailingContent: (@Composable RowScope.() -> Unit)? = null,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 3.dp, color = FieldStroke, shape = RoundedCornerShape(18.dp))
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        content()
        trailingContent?.invoke(this)
    }
}
