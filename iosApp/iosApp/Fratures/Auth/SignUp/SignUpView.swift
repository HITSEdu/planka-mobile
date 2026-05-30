//
//  SignUpView.swift
//  iosApp
//
//  Created by Sergei Zhukov on 24.05.2026.
//

import SwiftUI

struct SignUpView: View {
    let onSignInTap: () -> Void

    @EnvironmentObject private var session: SessionManager
    @StateObject private var viewModel: SignUpViewModel
    @State private var showPassword = false

    init(onSignInTap: @escaping () -> Void) {
        self.onSignInTap = onSignInTap
        let baseURL = PlankaAPIConfig.baseURL ?? URL(string: PlankaAPIConfig.defaultBaseURLString)!
        _viewModel = StateObject(wrappedValue: SignUpViewModel(authService: PlankaAuthService(baseURL: baseURL)))
    }

    var body: some View {
        ZStack(alignment: .topLeading) {

            LinearGradient(
                colors: [
                    Color(hex: "#0D0D0D"),
                    Color(hex: "#030C2A"),
                    Color(hex: "#00114D")
                ],
                startPoint: .top,
                endPoint: .bottom
            )
            .ignoresSafeArea()

            Text("Planka")
                .font(.ui(UIFont.Syncopate.Bold.title.withSize(48)))
                .foregroundColor(.white)
                .padding(.top, 18)
                .padding(.leading, 14)

            GeometryReader { geo in
                Image("flowers1")
                    .resizable()
                    .scaledToFit()
                    .frame(width: min(geo.size.width * 0.85, 450))
                    .zIndex(2)
            }

            VStack {
                Spacer()

                VStack(alignment: .leading, spacing: 12) {
                    Text("Регистрация")
                        .font(.ui(UIFont.Raleway.Bold.title.withSize(48)))
                        .foregroundColor(.white)
                        .padding(.leading, 8)

                    VStack(spacing: 16) {

                        VStack(alignment: .leading, spacing: 8) {
                            Text("Email")
                                .foregroundColor(.white)
                                .font(.ui(UIFont.Raleway.Bold.body.withSize(20)))

                            TextField("", text: $viewModel.email)
                                .textInputAutocapitalization(.never)
                                .keyboardType(.emailAddress)
                                .autocorrectionDisabled()
                                .padding(14)
                                .background(Color.clear)
                                .overlay(
                                    RoundedRectangle(cornerRadius: 18)
                                        .stroke(Color.white.opacity(0.95), lineWidth: 3)
                                )
                                .foregroundColor(.white)
                        }

                        VStack(alignment: .leading, spacing: 8) {
                            Text("Имя (опционально)")
                                .foregroundColor(.white)
                                .font(.ui(UIFont.Raleway.Bold.body.withSize(20)))

                            TextField("", text: $viewModel.name)
                                .textInputAutocapitalization(.words)
                                .autocorrectionDisabled()
                                .padding(14)
                                .background(Color.clear)
                                .overlay(
                                    RoundedRectangle(cornerRadius: 18)
                                        .stroke(Color.white.opacity(0.95), lineWidth: 3)
                                )
                                .foregroundColor(.white)
                        }

                        VStack(alignment: .leading, spacing: 8) {
                            Text("Пароль")
                                .foregroundColor(.white)
                                .font(.ui(UIFont.Raleway.Bold.body.withSize(20)))

                            HStack {
                                if showPassword {
                                    TextField("", text: $viewModel.password)
                                        .foregroundColor(.white)
                                } else {
                                    SecureField("", text: $viewModel.password)
                                        .foregroundColor(.white)
                                }

                                Button(action: { showPassword.toggle() }) {
                                    Image(systemName: showPassword ? "eye.slash" : "eye")
                                        .foregroundColor(.white.opacity(0.8))
                                }
                            }
                            .padding(14)
                            .overlay(
                                RoundedRectangle(cornerRadius: 18)
                                    .stroke(Color.white.opacity(0.95), lineWidth: 3)
                            )
                        }

                        VStack(alignment: .leading, spacing: 8) {
                            Text("Подтвердите пароль")
                                .foregroundColor(.white)
                                .font(.ui(UIFont.Raleway.Bold.body.withSize(20)))

                            HStack {
                                if showPassword {
                                    TextField("", text: $viewModel.confirmPassword)
                                        .foregroundColor(.white)
                                } else {
                                    SecureField("", text: $viewModel.confirmPassword)
                                        .foregroundColor(.white)
                                }

                                Button(action: { showPassword.toggle() }) {
                                    Image(systemName: showPassword ? "eye.slash" : "eye")
                                        .foregroundColor(.white.opacity(0.8))
                                }
                            }
                            .padding(14)
                            .overlay(
                                RoundedRectangle(cornerRadius: 18)
                                    .stroke(Color.white.opacity(0.95), lineWidth: 3)
                            )
                        }

                        Button(action: { viewModel.register() }) {
                            Text(viewModel.isLoading ? "Регистрация..." : "Зарегестрироваться")
                                .font(.ui(UIFont.Raleway.Bold.body.withSize(20)))
                                .foregroundColor(.white)
                                .frame(maxWidth: .infinity)
                                .padding(.vertical, 14)
                                .background(
                                    RoundedRectangle(cornerRadius: 18)
                                        .fill(Color.white.opacity(0.06))
                                )
                                .overlay(
                                    RoundedRectangle(cornerRadius: 18)
                                        .stroke(Color.white.opacity(0.95), lineWidth: 3)
                                )
                        }
                        .disabled(viewModel.isLoading)
                        .padding(.top, 15)

                        Rectangle()
                            .fill(Color.white.opacity(0.95))
                            .frame(height: 4)
                            .cornerRadius(2)
                            .padding(.horizontal, 6)

                        Button(action: onSignInTap) {
                            Text("Уже есть аккаунт? Войти")
                                .font(.ui(UIFont.Raleway.Regular.body))
                                .foregroundColor(.white.opacity(0.8))
                                .padding(12)
                                .frame(maxWidth: .infinity)
                                .background(
                                    RoundedRectangle(cornerRadius: 18)
                                        .fill(Color.white.opacity(0.03))
                                )
                                .overlay(
                                    RoundedRectangle(cornerRadius: 18)
                                        .stroke(Color.white.opacity(0.6), lineWidth: 1)
                                )
                        }
                    }
                    .padding(18)
                    .background(
                        LinearGradient(
                            colors: [Color(hex: "#2F3450").opacity(0.6), Color(hex: "#0B1B3A").opacity(0.5)],
                            startPoint: .top,
                            endPoint: .bottom
                        )
                    )
                    .overlay(
                        RoundedRectangle(cornerRadius: 32)
                            .stroke(Color.white.opacity(0.6), lineWidth: 2)
                    )
                    .cornerRadius(32)
                }
                .padding(.horizontal, 8)
            }
            .zIndex(2)
        }
        .onAppear {
            viewModel.onSuccess = { tokens in
                session.handleAuthSuccess(tokens: tokens)
            }
        }
        .alert(item: $viewModel.alert) { alert in
            Alert(
                title: Text(alert.title),
                message: Text(alert.message),
                dismissButton: .default(Text("OK"))
            )
        }
    }
}
