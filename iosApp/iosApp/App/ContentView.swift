//
//  ContentView.swift
//  iosApp
//
//  Created by Sergei Zhukov on 22.05.2026.
//

import SwiftUI

struct ContentView: View {
    @StateObject private var session: SessionManager = {
        let baseURL = PlankaAPIConfig.baseURL ?? URL(string: PlankaAPIConfig.defaultBaseURLString)!
        let sessionService = makeSessionService(baseURL: baseURL, storage: KeychainTokenStorage())
        return SessionManager(sessionService: sessionService)
    }()

    @State private var authScreen: AuthScreen = .signIn

    var body: some View {
        switch session.state {
        case .loading:
            ZStack {
                Color(hex: "#0D0D0D").ignoresSafeArea()
                ProgressView()
                    .tint(.white)
            }
            .onAppear { session.restoreSession() }

        case .unauthenticated:
            switch authScreen {
            case .signIn:
                SignInView(onSignUpTap: { authScreen = .signUp })
                    .environmentObject(session)

            case .signUp:
                SignUpView(onSignInTap: { authScreen = .signIn })
                    .environmentObject(session)
            }

        case .authenticated:
            MainScreenView()
                .environmentObject(session)
        }
    }
}

private enum AuthScreen {
    case signIn
    case signUp
}
