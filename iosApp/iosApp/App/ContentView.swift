//
//  ContentView.swift
//  iosApp
//
//  Created by Sergei Zhukov on 22.05.2026.
//

import SwiftUI

struct ContentView: View {
    @State private var authScreen: AuthScreen = .signIn

    var body: some View {
        switch authScreen {
        case .signIn:
            SignInView {
                authScreen = .signUp
            }
        case .signUp:
            SignUpView {
                authScreen = .signIn
            }
        }
    }
}
private enum AuthScreen {
    case signIn
    case signUp
}

