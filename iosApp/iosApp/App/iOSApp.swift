import SwiftUI
import UIKit

@main
struct iOSApp: App {
    init() {
        // Debug: list loaded fonts at app launch to verify bundled fonts
        UIFont.debugListAvailableFonts()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
