import Foundation

enum APIError: Error, LocalizedError, Equatable {
    case invalidBaseURL
    case requestEncodingFailed
    case transport(Error)
    case invalidResponse
    case http(statusCode: Int, message: String?)

    static func == (lhs: APIError, rhs: APIError) -> Bool {
        switch (lhs, rhs) {
        case (.invalidBaseURL, .invalidBaseURL):
            return true
        case (.requestEncodingFailed, .requestEncodingFailed):
            return true
        case (.invalidResponse, .invalidResponse):
            return true
        case let (.http(ls, lm), .http(rs, rm)):
            return ls == rs && lm == rm
        case let (.transport(le), .transport(re)):
            return le.localizedDescription == re.localizedDescription
        default:
            return false
        }
    }

    var errorDescription: String? {
        switch self {
        case .invalidBaseURL:
            return "Некорректный адрес сервера."
        case .requestEncodingFailed:
            return "Не удалось сформировать запрос."
        case .transport:
            return "Проблема с сетью. Попробуйте позже."
        case .invalidResponse:
            return "Некорректный ответ сервера."
        case let .http(_, message):
            return message ?? "Ошибка сервера."
        }
    }
}

struct APIErrorPayload: Decodable, Equatable {
    let error: String
}

