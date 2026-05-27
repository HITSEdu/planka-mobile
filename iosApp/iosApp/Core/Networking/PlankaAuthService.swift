import Foundation

protocol AuthService {
    func register(email: String, password: String, name: String?) async throws -> AuthTokenPair
    func login(email: String, password: String) async throws -> AuthTokenPair
    func refresh(refreshToken: String) async throws -> AuthTokenPair
    func logout(accessToken: String, refreshToken: String) async throws
    func me(accessToken: String) async throws -> UserProfile
}

struct AuthTokenPair: Equatable {
    let accessToken: String
    let refreshToken: String
}

struct UserProfile: Equatable {
    let id: String
    let email: String
    let name: String
}

final class PlankaAuthService: AuthService {
    private let baseURL: URL
    private let http: HTTPClient

    init(baseURL: URL, http: HTTPClient = URLSessionHTTPClient()) {
        self.baseURL = baseURL
        self.http = http
    }

    func register(email: String, password: String, name: String?) async throws -> AuthTokenPair {
        let response = try await http.send(
            jsonPost(url: baseURL.appending(path: "/auth/register"),
                     body: RegisterRequest(email: email, password: password, name: name)),
            decodeTo: TokenResponse.self
        )
        return response.tokenPair
    }

    func login(email: String, password: String) async throws -> AuthTokenPair {
        let response = try await http.send(
            jsonPost(url: baseURL.appending(path: "/auth/login"),
                     body: LoginRequest(email: email, password: password)),
            decodeTo: TokenResponse.self
        )
        return response.tokenPair
    }

    func refresh(refreshToken: String) async throws -> AuthTokenPair {
        let response = try await http.send(
            jsonPost(url: baseURL.appending(path: "/auth/refresh"),
                     body: RefreshRequest(refreshToken: refreshToken)),
            decodeTo: TokenResponse.self
        )
        return response.tokenPair
    }

    func logout(accessToken: String, refreshToken: String) async throws {
        var request = jsonPost(
            url: baseURL.appending(path: "/auth/logout"),
            body: LogoutRequest(refreshToken: refreshToken)
        )
        request.setValue("Bearer \(accessToken)", forHTTPHeaderField: "Authorization")
        _ = try? await http.send(request, decodeTo: EmptyResponse.self)
    }

    func me(accessToken: String) async throws -> UserProfile {
        var request = URLRequest(url: baseURL.appending(path: "/auth/me"))
        request.httpMethod = "GET"
        request.setValue("Bearer \(accessToken)", forHTTPHeaderField: "Authorization")

        let response = try await http.send(request, decodeTo: UserResponse.self)
        return UserProfile(id: response.id, email: response.email, name: response.name)
    }


    private func jsonPost<Body: Encodable>(url: URL, body: Body) -> URLRequest {
        var request = URLRequest(url: url)
        request.httpMethod = "POST"
        request.setValue("application/json", forHTTPHeaderField: "Content-Type")
        request.httpBody = try? JSONEncoder().encode(body)
        return request
    }
}


private struct RegisterRequest: Encodable {
    let email: String
    let password: String
    let name: String?
}

private struct LoginRequest: Encodable {
    let email: String
    let password: String
}

private struct RefreshRequest: Encodable {
    let refreshToken: String

    enum CodingKeys: String, CodingKey {
        case refreshToken = "refresh_token"
    }
}

private struct LogoutRequest: Encodable {
    let refreshToken: String

    enum CodingKeys: String, CodingKey {
        case refreshToken = "refresh_token"
    }
}

private struct TokenResponse: Decodable {
    let accessToken: String
    let refreshToken: String

    enum CodingKeys: String, CodingKey {
        case accessToken = "access_token"
        case refreshToken = "refresh_token"
    }

    var tokenPair: AuthTokenPair {
        AuthTokenPair(accessToken: accessToken, refreshToken: refreshToken)
    }
}

private struct UserResponse: Decodable {
    let id: String
    let email: String
    let name: String
}

private struct EmptyResponse: Decodable {}
