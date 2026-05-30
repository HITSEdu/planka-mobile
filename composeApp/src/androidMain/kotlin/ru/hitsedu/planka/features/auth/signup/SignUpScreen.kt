package ru.hitsedu.planka.features.auth.signup

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import ru.hitsedu.planka.R
import ru.hitsedu.planka.auth.domain.model.AuthTokenPair
import ru.hitsedu.planka.features.elements.PlankaPrimaryButton
import ru.hitsedu.planka.features.elements.PlankaSecondaryButton
import ru.hitsedu.planka.features.auth.elements.AuthArtwork
import ru.hitsedu.planka.features.auth.elements.AuthErrorDialog
import ru.hitsedu.planka.features.auth.elements.AuthPasswordField
import ru.hitsedu.planka.features.auth.elements.AuthScreenScaffold
import ru.hitsedu.planka.features.auth.elements.AuthSeparator
import ru.hitsedu.planka.features.auth.elements.AuthTextField
import ru.hitsedu.planka.features.auth.elements.iosArtworkWidth

@Composable
fun SignUpScreen(
    viewModel: SignUpViewModel,
    onSignInTap: () -> Unit,
    onSuccess: (AuthTokenPair) -> Unit,
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.authSuccess) {
        state.authSuccess?.let {
            onSuccess(it)
            viewModel.consumeAuthSuccess()
        }
    }

    AuthScreenScaffold(
        title = "Регистрация",
        titleTopSpacer = 118.dp,
        artwork = {
            AuthArtwork(
                imageRes = R.drawable.auth_flowers1,
                width = iosArtworkWidth(maxWidth),
                modifier = Modifier
                    .align(Alignment.TopStart)
            )
        },
    ) {
        AuthTextField(
            label = "Email",
            value = state.email,
            onValueChange = viewModel::onEmailChange,
            keyboardType = KeyboardType.Email,
        )
        AuthTextField(
            label = "Имя (опционально)",
            value = state.name,
            onValueChange = viewModel::onNameChange,
        )
        AuthPasswordField(
            label = "Пароль",
            value = state.password,
            onValueChange = viewModel::onPasswordChange,
            showPassword = state.showPassword,
            onToggleVisibility = viewModel::onPasswordVisibilityChange,
        )
        AuthPasswordField(
            label = "Подтвердите пароль",
            value = state.confirmPassword,
            onValueChange = viewModel::onConfirmPasswordChange,
            showPassword = state.showPassword,
            onToggleVisibility = viewModel::onPasswordVisibilityChange,
        )
        PlankaPrimaryButton(
            text = if (state.isLoading) "Регистрация..." else "Зарегистрироваться",
            enabled = !state.isLoading,
            onClick = viewModel::register,
        )
        AuthSeparator()
        PlankaSecondaryButton(
            text = "Уже есть аккаунт? Войти",
            onClick = onSignInTap,
        )
    }

    state.alert?.let {
        AuthErrorDialog(alert = it, onDismiss = viewModel::dismissAlert)
    }
}
