import Foundation
import Security

protocol TokenStorage {
    func load() -> AuthTokenPair?
    func save(_ tokens: AuthTokenPair)
    func clear()
}

final class KeychainTokenStorage: TokenStorage {
    private let accessTokenKey = "planka.accessToken"
    private let refreshTokenKey = "planka.refreshToken"

    func load() -> AuthTokenPair? {
        guard
            let access = keychainRead(key: accessTokenKey),
            let refresh = keychainRead(key: refreshTokenKey)
        else { return nil }
        return AuthTokenPair(accessToken: access, refreshToken: refresh)
    }

    func save(_ tokens: AuthTokenPair) {
        keychainWrite(key: accessTokenKey, value: tokens.accessToken)
        keychainWrite(key: refreshTokenKey, value: tokens.refreshToken)
    }

    func clear() {
        keychainDelete(key: accessTokenKey)
        keychainDelete(key: refreshTokenKey)
    }


    private func keychainRead(key: String) -> String? {
        let query: [CFString: Any] = [
            kSecClass: kSecClassGenericPassword,
            kSecAttrAccount: key,
            kSecReturnData: true,
            kSecMatchLimit: kSecMatchLimitOne
        ]
        var result: AnyObject?
        let status = SecItemCopyMatching(query as CFDictionary, &result)
        guard status == errSecSuccess,
              let data = result as? Data,
              let value = String(data: data, encoding: .utf8) else { return nil }
        return value
    }

    private func keychainWrite(key: String, value: String) {
        guard let data = value.data(using: .utf8) else { return }

        let query: [CFString: Any] = [
            kSecClass: kSecClassGenericPassword,
            kSecAttrAccount: key
        ]
        let attributes: [CFString: Any] = [kSecValueData: data]

        if SecItemCopyMatching(query as CFDictionary, nil) == errSecSuccess {
            SecItemUpdate(query as CFDictionary, attributes as CFDictionary)
        } else {
            var item = query
            item[kSecValueData] = data
            SecItemAdd(item as CFDictionary, nil)
        }
    }

    private func keychainDelete(key: String) {
        let query: [CFString: Any] = [
            kSecClass: kSecClassGenericPassword,
            kSecAttrAccount: key
        ]
        SecItemDelete(query as CFDictionary)
    }
}
