import Foundation
import Shared

protocol AuthService {
    func register(email: String, password: String, name: String?) async throws -> AuthTokenPair
    func login(email: String, password: String) async throws -> AuthTokenPair
    func refresh(refreshToken: String) async throws -> AuthTokenPair
    func logout(accessToken: String, refreshToken: String) async throws
    func me(accessToken: String) async throws -> UserProfile
}

final class PlankaAuthService: AuthService {
    private let client: Shared.PlankaAuthService

    init(baseURL: URL) {
        self.client = Shared.PlankaAuthService(baseUrl: baseURL.absoluteString, engine: nil)
    }

    func register(email: String, password: String, name: String?) async throws -> AuthTokenPair {
        try await perform {
            try await client.register(email: email, password: password, name: name)
        }
    }

    func login(email: String, password: String) async throws -> AuthTokenPair {
        try await perform {
            try await client.login(email: email, password: password)
        }
    }

    func refresh(refreshToken: String) async throws -> AuthTokenPair {
        try await perform {
            try await client.refresh(refreshToken: refreshToken)
        }
    }

    func logout(accessToken: String, refreshToken: String) async throws {
        let _: Void = try await perform {
            try await client.logout(accessToken: accessToken, refreshToken: refreshToken)
        }
    }

    func me(accessToken: String) async throws -> UserProfile {
        try await perform {
            try await client.me(accessToken: accessToken)
        }
    }

    private func perform<T>(_ operation: () async throws -> T) async throws -> T {
        do {
            return try await operation()
        } catch {
            throw APIError(sharedError: error)
        }
    }
}

func makeSessionService(baseURL: URL, storage: SessionTokenStorage) -> Shared.PlankaSessionService {
    Shared.PlankaSessionService(baseUrl: baseURL.absoluteString, storage: storage, engine: nil)
}
