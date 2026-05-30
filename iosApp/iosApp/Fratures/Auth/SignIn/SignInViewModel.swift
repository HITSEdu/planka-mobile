import Foundation
import Shared

@MainActor
final class SignInViewModel: ObservableObject {
    struct AlertState: Identifiable {
        let id = UUID()
        let title: String
        let message: String
    }

    @Published var email = ""
    @Published var password = ""
    @Published var isLoading = false
    @Published var alert: AlertState?

    private let authService: AuthService
    var onSuccess: ((AuthTokenPair) -> Void)?

    init(authService: AuthService) {
        self.authService = authService
    }

    func login() {
        let emailTrimmed = email.trimmingCharacters(in: .whitespacesAndNewlines)

        guard !emailTrimmed.isEmpty else {
            alert = AlertState(title: "Ошибка", message: "Email обязателен.")
            return
        }
        guard !password.isEmpty else {
            alert = AlertState(title: "Ошибка", message: "Пароль обязателен.")
            return
        }

        isLoading = true
        Task {
            defer { isLoading = false }
            do {
                let tokens = try await authService.login(email: emailTrimmed, password: password)
                onSuccess?(tokens)
            } catch let api as APIError {
                alert = AlertState(title: "Не удалось войти", message: api.errorDescription ?? "Ошибка.")
            } catch {
                alert = AlertState(title: "Не удалось войти", message: "Неизвестная ошибка.")
            }
        }
    }
}
