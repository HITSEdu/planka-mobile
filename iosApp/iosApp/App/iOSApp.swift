import SwiftUI
import UIKit

@main
struct iOSApp: App {
    init() {
        UIFont.debugListAvailableFonts()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
