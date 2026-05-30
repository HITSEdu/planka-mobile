import Foundation
import Shared

@MainActor
final class SessionManager: ObservableObject {
    enum State {
        case loading
        case authenticated
        case unauthenticated
    }

    @Published private(set) var state: State = .loading

    private let sessionService: PlankaSessionService

    init(sessionService: PlankaSessionService) {
        self.sessionService = sessionService
    }

    func restoreSession() {
        Task {
            do {
                let restored = try await sessionService.restore().boolValue
                state = restored ? .authenticated : .unauthenticated
            } catch {
                state = .unauthenticated
            }
        }
    }

    func handleAuthSuccess(tokens: AuthTokenPair) {
        sessionService.save(tokens: tokens)
        state = .authenticated
    }

    func logout() {
        state = .unauthenticated
        Task {
            try? await sessionService.logout()
        }
    }
}
