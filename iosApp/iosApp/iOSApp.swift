import SwiftUI
import ComposeApp

//@main
//struct iOSApp: App {
//    var body: some Scene {
////        WindowGroup {
////            ContentView()
////                .onOpenURL(perform: { url in
////                    ExternalUriHandler.shared.onNewUri(uri: url.absoluteString)
////                })
////        }
//    }
//}



//
//@main
//struct iOSApp: App {
//
//    @State private var path = NavigationPath()
//
//    var body: some Scene {
//        WindowGroup {
//            NavigationStack(path: $path) {
//                IOSScreen1(path: $path)
//                    
//            }
//        }
//    }
//}

enum AppRoute: Hashable {
    case screen1
    case screen2
    case screen3
    case screen4
    case screen5
    case shared
}

@main
struct iOSApp: App {

    @State private var path = NavigationPath()

    var body: some Scene {
        WindowGroup {
            NavigationStack(path: $path) {
                IOSScreen1(path: $path)
                    .navigationDestination(for: AppRoute.self) { route in
                        switch route {
                        case .screen2:
                            IOSScreen2(path: $path)
                        case .screen3:
                            IOSScreen3(path: $path)
                        case .screen4:
                            IOSScreen4(path: $path)
                        case .screen5:
                            IOSScreen5(path: $path)
                        case .shared:
                            SharedScreenHost(
                                onExitSharedScreen: {
                                    // ✅ remove ONLY shared screen
                                    if !path.isEmpty {
                                        path.removeLast()
                                    }
                                }
                            )
                        default:
                            EmptyView()
                        }
                    }
            }
        }
    }
}





struct SharedScreenHost: UIViewControllerRepresentable {

    let onExitSharedScreen: () -> Void

    func makeUIViewController(context: Context) -> UIViewController {
        SharedViewControllerKt.SharedViewController(
            onExitSharedScreen : onExitSharedScreen
        )
    }

    func updateUIViewController(
        _ uiViewController: UIViewController,
        context: Context
    ) {}
}

