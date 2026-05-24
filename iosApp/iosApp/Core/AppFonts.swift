import SwiftUI
import UIKit

extension UIFont {
    private static func loadFont(named name: String, size: CGFloat) -> UIFont {
        if let f = UIFont(name: name, size: size) { return f }
        // Fallback to system font to avoid crashes if font not registered
        return UIFont.systemFont(ofSize: size)
    }

    enum Raleway {
        enum Bold {
            private static let app = loadFont(named: "Raleway-Bold", size: 28)

            static let body = scaledFont(for: app.withSize(16), textStyle: .body)
            static let title = scaledFont(for: app.withSize(48), textStyle: .title1)
        }

        enum Regular {
            private static let app = loadFont(named: "Raleway-Regular", size: 28)

            static let body = scaledFont(for: app.withSize(16), textStyle: .body)
        }
    }

    enum Syncopate {
        enum Bold {
            private static let app = loadFont(named: "Syncopate-Bold", size: 28)

            static let body = scaledFont(for: app.withSize(16), textStyle: .body)
            static let title = scaledFont(for: app.withSize(40), textStyle: .title1)
        }

        enum Regular {
            private static let app = loadFont(named: "Syncopate-Regular", size: 28)

            static let body = scaledFont(for: app.withSize(16), textStyle: .body)
        }
    }

    static func scaledFont(for font: UIFont, textStyle: UIFont.TextStyle) -> UIFont {
        return UIFontMetrics(forTextStyle: textStyle).scaledFont(for: font)
    }
}

extension UIFont {
    /// Debug helper: prints available font families and names to console.
    static func debugListAvailableFonts() {
        for family in UIFont.familyNames.sorted() {
            print("Family: \(family)")
            for name in UIFont.fontNames(forFamilyName: family).sorted() {
                print("  \"\(name)\"")
            }
        }
    }
}

extension Font {
    /// Create a SwiftUI `Font` from a scaled `UIFont`.
    static func ui(_ uiFont: UIFont) -> Font {
        return Font(uiFont)
    }
}
