package ru.hitsedu.planka

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.hitsedu.planka.core.di.AppContainer
import ru.hitsedu.planka.features.elements.PlankaLoadingScreen
import ru.hitsedu.planka.core.session.SessionState
import ru.hitsedu.planka.core.session.SessionViewModel
import ru.hitsedu.planka.features.auth.signin.SignInScreen
import ru.hitsedu.planka.features.auth.signin.SignInViewModel
import ru.hitsedu.planka.features.auth.signup.SignUpScreen
import ru.hitsedu.planka.features.auth.signup.SignUpViewModel
import ru.hitsedu.planka.features.main.MainScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        val context = LocalContext.current.applicationContext
        val container = remember { AppContainer(context) }
        val sessionViewModel = plankaViewModel { SessionViewModel(container.sessionService) }
        val signInViewModel = plankaViewModel { SignInViewModel(container.loginUseCase) }
        val signUpViewModel = plankaViewModel { SignUpViewModel(container.registerUseCase) }
        val sessionState by sessionViewModel.state.collectAsState()
        var authScreen by rememberSaveable { mutableStateOf(AuthScreen.SignIn) }

        LaunchedEffect(Unit) {
            sessionViewModel.restoreSession()
        }

        when (sessionState) {
            SessionState.Loading -> PlankaLoadingScreen()
            SessionState.Unauthenticated -> when (authScreen) {
                AuthScreen.SignIn -> SignInScreen(
                    viewModel = signInViewModel,
                    onSignUpTap = { authScreen = AuthScreen.SignUp },
                    onSuccess = sessionViewModel::handleAuthSuccess,
                )

                AuthScreen.SignUp -> SignUpScreen(
                    viewModel = signUpViewModel,
                    onSignInTap = { authScreen = AuthScreen.SignIn },
                    onSuccess = sessionViewModel::handleAuthSuccess,
                )
            }

            SessionState.Authenticated -> MainScreen(
                onLogout = sessionViewModel::logout,
            )
        }
    }
}

private enum class AuthScreen {
    SignIn,
    SignUp,
}

@Composable
private inline fun <reified VM : ViewModel> plankaViewModel(crossinline create: () -> VM): VM =
    viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T = create() as T
        }
    )
