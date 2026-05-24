//
//  SignUpView.swift
//  iosApp
//
//  Created by Sergei Zhukov on 24.05.2026.
//

import SwiftUI


struct SignUpView: View {
    let  : () -> Void

    @State private var email = ""
    @State private var password = ""
    @State private var confirmPassword = ""
    @State private var showPassword = false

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
//                    .offset(x: geo.size.width * -0.15)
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

                            TextField("", text: $email)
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
                                    TextField("", text: $password)
                                        .foregroundColor(.white)
                                } else {
                                    SecureField("", text: $password)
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
                                    TextField("", text: $password)
                                        .foregroundColor(.white)
                                } else {
                                    SecureField("", text: $password)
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
                        
//                        Spacer().frame(height: 20)

                        
                        Button(action: {
                            
                        }) {
                            Text("Зарегестрироваться")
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
                        }.padding(.top, 15)

                        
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
    }
}




