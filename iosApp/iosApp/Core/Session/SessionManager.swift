import Foundation

@MainActor
final class SessionManager: ObservableObject {
    enum State {
        case loading
        case authenticated
        case unauthenticated
    }

    @Published private(set) var state: State = .loading

    private let authService: AuthService
    private let storage: TokenStorage

    init(authService: AuthService, storage: TokenStorage) {
        self.authService = authService
        self.storage = storage
    }

    func restoreSession() {
        guard let tokens = storage.load() else {
            state = .unauthenticated
            return
        }

        Task {
            do {
                let fresh = try await authService.refresh(refreshToken: tokens.refreshToken)
                storage.save(fresh)
                state = .authenticated
            } catch {
                storage.clear()
                state = .unauthenticated
            }
        }
    }



    func handleAuthSuccess(tokens: AuthTokenPair) {
        storage.save(tokens)
        state = .authenticated
    }


    func logout() {
        let tokens = storage.load()
        storage.clear()
        state = .unauthenticated

        guard let tokens else { return }
        Task {
            try? await authService.logout(
                accessToken: tokens.accessToken,
                refreshToken: tokens.refreshToken
            )
        }
    }
}
