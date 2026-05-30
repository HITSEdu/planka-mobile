import Foundation
import Shared

@MainActor
final class SignUpViewModel: ObservableObject {
    struct AlertState: Identifiable {
        let id = UUID()
        let title: String
        let message: String
    }

    @Published var email = ""
    @Published var password = ""
    @Published var confirmPassword = ""
    @Published var name = ""
    @Published var isLoading = false
    @Published var alert: AlertState?

    private let authService: AuthService
    var onSuccess: ((AuthTokenPair) -> Void)?

    init(authService: AuthService) {
        self.authService = authService
    }

    func register() {
        let emailTrimmed = email.trimmingCharacters(in: .whitespacesAndNewlines)
        let nameTrimmed = name.trimmingCharacters(in: .whitespacesAndNewlines)

        guard !emailTrimmed.isEmpty else {
            alert = AlertState(title: "Ошибка", message: "Email обязателен.")
            return
        }
        guard password.count >= 8 else {
            alert = AlertState(title: "Ошибка", message: "Пароль должен быть минимум 8 символов.")
            return
        }
        guard password == confirmPassword else {
            alert = AlertState(title: "Ошибка", message: "Пароли не совпадают.")
            return
        }

        isLoading = true
        Task {
            defer { isLoading = false }
            do {
                let tokens = try await authService.register(
                    email: emailTrimmed,
                    password: password,
                    name: nameTrimmed.isEmpty ? nil : nameTrimmed
                )
                onSuccess?(tokens)
            } catch let api as APIError {
                alert = AlertState(title: "Не удалось зарегистрироваться", message: api.errorDescription ?? "Ошибка.")
            } catch {
                alert = AlertState(title: "Не удалось зарегистрироваться", message: "Неизвестная ошибка.")
            }
        }
    }
}
