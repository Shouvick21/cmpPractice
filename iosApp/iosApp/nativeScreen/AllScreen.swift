//
//  AllScreen.swift
//  iosApp
//
//  Created by Shouvick Bachhar on 16/01/26.
//

import SwiftUI

//struct IOSScreen1: View {
//    @Binding var path: NavigationPath
//    
//    var body: some View {
//        VStack(spacing: 16) {
//            Text("native Screen 1")
//
//            NavigationLink("Go to native Screen 2") {
//                IOSScreen2(path: $path)
//            }
//        }
//        .frame(maxWidth: .infinity, maxHeight: .infinity)
//        .background(Color.white)
//        .navigationTitle("Screen 1")
//    }
//}
//
//struct IOSScreen2: View {
//    @Binding var path: NavigationPath
//    var body: some View {
//        VStack(spacing: 16) {
//            Text("native Screen 2")
//
//            NavigationLink("Go to native Screen 3") {
//                 IOSScreen3(path: $path)
//                
//
//            }
//        }
//        .frame(maxWidth: .infinity, maxHeight: .infinity)
//        .background(Color.white)
//        
//    }
//}
//struct IOSScreen3 : View {
//    @Binding var path: NavigationPath
//    var body: some View {
//        VStack(spacing: 16){
//            Text("native Screen 3")
//            NavigationLink("Go to native Screen 4"){
//                IOSScreen4(path: $path)
//            }
//        }
//    }
//}
//struct IOSScreen4: View {
//    @Binding var path: NavigationPath
//    var body: some View {
//        VStack(spacing: 16) {
//            Text("native Screen 4")
//
//            NavigationLink("Go to native Screen 5") {
//                IOSScreen5(path: $path)
//            }
//        }
//        .frame(maxWidth: .infinity, maxHeight: .infinity)
//        .background(Color.white)
//        
//    }
//}
//struct IOSScreen5: View {
//    @Binding var path: NavigationPath
//    var body: some View {
//        VStack(spacing: 16) {
//            Text("native Screen 5")
//
//            NavigationLink("Go to Shared Screen 1") {
//
//                SharedScreenHost(onExitSharedScreen: {
//                    if !path.isEmpty {
//                                path.removeLast()
//                    }
//                })
//            }
//        }
//        .frame(maxWidth: .infinity, maxHeight: .infinity)
//        .background(Color.white)
//        
//    }
//}

struct IOSScreen1: View {
    @Binding var path: NavigationPath

    var body: some View {
        VStack(spacing: 16) {
            Text("native Screen 1")

            Button("Go to native Screen 2") {
                path.append(AppRoute.screen2)
            }
        }
    }
}

struct IOSScreen2: View {
    @Binding var path: NavigationPath

    var body: some View {
        VStack(spacing: 16) {
            Text("native Screen 2")

            Button("Go to native Screen 3") {
                path.append(AppRoute.screen3)
            }
        }
    }
}
struct IOSScreen3: View {
    @Binding var path: NavigationPath

    var body: some View {
        VStack(spacing: 16) {
            Text("native Screen 3")

            Button("Go to native Screen 4") {
                path.append(AppRoute.screen4)
            }
        }
    }
}
struct IOSScreen4: View {
    @Binding var path: NavigationPath

    var body: some View {
        VStack(spacing: 16) {
            Text("native Screen 4")

            Button("Go to native Screen 5") {
                path.append(AppRoute.screen5)
            }
        }
    }
}
struct IOSScreen5: View {
    @Binding var path: NavigationPath

    var body: some View {
        VStack(spacing: 16) {
            Text("native Screen 5")

            Button("Go to Shared Screen") {
                path.append(AppRoute.shared) // 🔥 REQUIRED
            }
        }
    }
}



//#Preview {
//    IOSScreen1()
//}
