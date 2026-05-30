import SwiftUI

struct MainScreenView: View {
    @EnvironmentObject private var session: SessionManager

    var body: some View {
        ZStack {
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

            VStack(spacing: 24) {
                Text("Main Screen")
                    .font(.ui(UIFont.Raleway.Bold.title.withSize(34)))
                    .foregroundColor(.white)

                Text("Заглушка")
                    .font(.ui(UIFont.Raleway.Regular.body))
                    .foregroundColor(.white.opacity(0.85))

                Button(action: { session.logout() }) {
                    Text("Выйти")
                        .font(.ui(UIFont.Raleway.Bold.body.withSize(18)))
                        .foregroundColor(.white)
                        .frame(maxWidth: .infinity)
                        .padding(.vertical, 14)
                        .background(
                            RoundedRectangle(cornerRadius: 18)
                                .fill(Color.white.opacity(0.06))
                        )
                        .overlay(
                            RoundedRectangle(cornerRadius: 18)
                                .stroke(Color.white.opacity(0.6), lineWidth: 2)
                        )
                }
                .padding(.horizontal, 32)
                .padding(.top, 16)
            }
        }
    }
}
