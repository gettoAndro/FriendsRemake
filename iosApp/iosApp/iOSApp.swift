import SwiftUI
import ComposeApp

@main
struct iOSApp: App {

    init() {
        IosKoinKt.doInitKoinForIOS()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
