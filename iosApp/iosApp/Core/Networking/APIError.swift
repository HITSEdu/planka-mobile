import Foundation
import Shared

enum APIError: Error, LocalizedError, Equatable {
    case transport(Error)
    case invalidResponse
    case http(statusCode: Int, message: String?)
    case shared(message: String)

    static func == (lhs: APIError, rhs: APIError) -> Bool {
        switch (lhs, rhs) {
        case (.invalidResponse, .invalidResponse):
            return true
        case let (.http(ls, lm), .http(rs, rm)):
            return ls == rs && lm == rm
        case let (.shared(lm), .shared(rm)):
            return lm == rm
        case let (.transport(le), .transport(re)):
            return le.localizedDescription == re.localizedDescription
        default:
            return false
        }
    }

    var errorDescription: String? {
        switch self {
        case .transport:
            return "Проблема с сетью. Попробуйте позже."
        case .invalidResponse:
            return "Некорректный ответ сервера."
        case let .http(_, message):
            return message ?? "Ошибка сервера."
        case let .shared(message):
            return message
        }
    }

    init(sharedError error: Error) {
        let nsError = error as NSError

        if let apiError = nsError.kotlinException as? PlankaApiException {
            self = .shared(message: apiError.userMessage)
            return
        }

        self = .transport(error)
    }
}
