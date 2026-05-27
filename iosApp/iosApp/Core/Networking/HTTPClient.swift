import Foundation

protocol HTTPClient {
    func send<T: Decodable>(_ request: URLRequest, decodeTo: T.Type) async throws -> T
}

final class URLSessionHTTPClient: HTTPClient {
    private let session: URLSession

    init(session: URLSession = .shared) {
        self.session = session
    }

    func send<T: Decodable>(_ request: URLRequest, decodeTo: T.Type) async throws -> T {
        do {
            let (data, response) = try await session.data(for: request)
            guard let http = response as? HTTPURLResponse else {
                throw APIError.invalidResponse
            }

            guard (200...299).contains(http.statusCode) else {
                let message = Self.decodeErrorMessage(from: data)
                throw APIError.http(statusCode: http.statusCode, message: message)
            }

            do {
                return try JSONDecoder().decode(T.self, from: data)
            } catch {
                throw APIError.invalidResponse
            }
        } catch let api as APIError {
            throw api
        } catch {
            throw APIError.transport(error)
        }
    }

    private static func decodeErrorMessage(from data: Data) -> String? {
        if let payload = try? JSONDecoder().decode(APIErrorPayload.self, from: data) {
            return payload.error
        }
        return nil
    }
}

