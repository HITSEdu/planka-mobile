import Foundation

enum PlankaAPIConfig {
    static let defaultBaseURLString = "http://localhost:8080"

    static var baseURL: URL? {
        URL(string: defaultBaseURLString)
    }
}

